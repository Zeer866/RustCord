//! Rust-first mobile UI foundation and JNI bridge for RustCord.
 //!
 //! The Android Activity is a thin host. Mobile application logic and the
 //! native bridge live in this Rust crate, isolated from the desktop binary.

use egui::{Align, Layout, RichText, Ui};
use jni::objects::JClass;
use jni::sys::jstring;
use jni::JNIEnv;

/// The initial lightweight navigation destinations.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum MobileTab {
    #[default]
    Servers,
    Messages,
    Profile,
}

/// Minimal responsive shell for the future native egui Android renderer.
pub fn render_mobile_shell(ui: &mut Ui, selected: &mut MobileTab) {
    ui.with_layout(Layout::top_down(Align::Min), |ui| {
        ui.heading(RichText::new("RustCord").strong());
        ui.label("Android · Lite · ARM64");
        ui.separator();

        match selected {
            MobileTab::Servers => {
                ui.heading("Servers");
                ui.label("Your servers will appear here after sign-in.");
            }
            MobileTab::Messages => {
                ui.heading("Messages");
                ui.label("Your conversations will appear here.");
            }
            MobileTab::Profile => {
                ui.heading("Profile");
                ui.label("Account details and settings.");
            }
        }

        ui.with_layout(Layout::bottom_up(Align::Center), |ui| {
            ui.horizontal_wrapped(|ui| {
                if ui.selectable_label(*selected == MobileTab::Servers, "Servers").clicked() {
                    *selected = MobileTab::Servers;
                }
                if ui.selectable_label(*selected == MobileTab::Messages, "Messages").clicked() {
                    *selected = MobileTab::Messages;
                }
                if ui.selectable_label(*selected == MobileTab::Profile, "Profile").clicked() {
                    *selected = MobileTab::Profile;
                }
            });
        });
    });
}

/// Stable bridge value exposed to Android.
pub fn app_name() -> &'static str {
    "RustCord"
}

/// JNI entry point called by com.rustcord.mobile.MainActivity.
#[no_mangle]
pub extern "system" fn Java_com_rustcord_mobile_MainActivity_nativeAppName(
    mut env: JNIEnv,
    _activity: JClass,
) -> jstring {
    env.new_string(app_name())
        .map_or(std::ptr::null_mut(), |value| value.into_raw())
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn app_name_is_stable() {
        assert_eq!(app_name(), "RustCord");
    }

    #[test]
    fn default_tab_is_servers() {
        assert_eq!(MobileTab::default(), MobileTab::Servers);
    }
}
