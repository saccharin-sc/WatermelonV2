#!/bin/bashç

# THIS IS EXCLUSIVELY FOR DEBIAN 13 with GNOME 48.7
# THIS IS BEFORE FULL ADOPTION OF DEB882

set -euo pipefail

echo "DEBIAN POST-INSTALL SCRIPT for GNOME Shell 48.7"

# Add sources.list to apt
sudo cat << 'EOF' > /etc/apt/sources.list

deb https://deb.debian.org/debian/ trixie contrib main non-free non-free-firmware

deb https://deb.debian.org/debian/ trixie-updates contrib main non-free non-free-firmware

deb https://deb.debian.org/debian/ trixie-proposed-updates contrib main non-free non-free-firmware

deb https://deb.debian.org/debian/ trixie-backports contrib main non-free non-free-firmware

deb https://security.debian.org/debian-security/ trixie-security contrib main non-free non-free-firmware
EOF

# Prompt to update

echo "Do you want to update the system (Recommended)"?
read -rp "(Y/N): " should_update

if [[ "$should_update" == "Y" || "$should_update" == "y" ]]; then
  sudo apt update -y && sudo apt upgrade -y
  sudo apt full-upgrade -y
else
  echo aborted
fi

# Capslock delay fix
sudo apt install dbus-x11

sudo cat << 'EOF' > /usr/share/X11/xkb/symbols/capslock
default  hidden partial modifier_keys
xkb_symbols "capslock" {
    replace key <CAPS> { [ Caps_Lock ], type[group1] = "ONE_LEVEL" };
    modifier_map Lock { Caps_Lock };
};

hidden partial modifier_keys
xkb_symbols "shiftlock" {
    replace key <CAPS> { [ Shift_Lock ], type[group1] = "ONE_LEVEL" };
    modifier_map Shift { Shift_Lock };
};

hidden partial modifier_keys
xkb_symbols "swapescape" {
    key <CAPS> { [ Escape ], type[group1] = "ONE_LEVEL" };
    key <ESC>  { [ Caps_Lock ] };
};

hidden partial modifier_keys
xkb_symbols "escape" {
    key <CAPS> { [ Escape ], type[group1] = "ONE_LEVEL" };
};

hidden partial modifier_keys
xkb_symbols "escape_shifted_capslock" {
    key <CAPS> {
        type[Group1] = "TWO_LEVEL",
        symbols[Group1] = [ Escape, Caps_Lock ],
        actions[Group1] = [ NoAction(), LockMods(modifiers = Lock) ]
    };
};

hidden partial modifier_keys
xkb_symbols "escape_shifted_compose" {
    key <CAPS> {
        type[Group1] = "TWO_LEVEL",
        symbols[Group1] = [ Escape, Multi_key ],
        actions[Group1] = [ NoAction(), NoAction() ]
    };
};

hidden partial modifier_keys
xkb_symbols "backspace" {
    key <CAPS> { [ BackSpace ], type[group1] = "ONE_LEVEL" };
};

hidden partial modifier_keys
xkb_symbols "super" {
    key <CAPS> { [ Super_L ], type[group1] = "ONE_LEVEL" };
    modifier_map Mod4 { <CAPS> };
};

hidden partial modifier_keys
xkb_symbols "hyper" {
    key <CAPS> { [ Hyper_L ], type[group1] = "ONE_LEVEL" };
    modifier_map Mod4 { <CAPS> };
};

hidden partial modifier_keys
xkb_symbols "menu" {
    key <CAPS> { [ Menu ], type[group1] = "ONE_LEVEL" };
};

hidden partial modifier_keys
xkb_symbols "numlock" {
    key <CAPS> { [ Num_Lock ], type[group1] = "ONE_LEVEL" };
};

// This changes the <CAPS> key to become a Control modifier,
// but it will still produce the Caps_Lock keysym.
hidden partial modifier_keys
xkb_symbols "ctrl_modifier" {
          key <CAPS> {
              type="ALPHABETIC",
              repeat=No,
              symbols[Group1]= [ Caps_Lock, Caps_Lock ],
              actions[Group1]= [ LockMods(modifiers=Lock),
                                 LockMods(modifiers=Shift+Lock,affect=unlock) ]
          };
};

hidden partial modifier_keys
xkb_symbols "none" {
    key <CAPS> { [ VoidSymbol ], type[group1] = "ONE_LEVEL" };
};

// For layouts having digits on the 2nd level on the digits row and key type
// FOUR_LEVEL (e.g. fr(basic) and be(basic)), this makes CapsLock give the digits
// by changing their key type to FOUR_LEVEL_SEMIALPHABETIC. Note that this has the
// drawback that the uppercases À, È, É and Ç are no longer available, as those
// layouts rely on internal capitalization rules for those letters.
hidden partial alphanumeric_keys
xkb_symbols "digits_row" {
    key.type[group1] = "FOUR_LEVEL_SEMIALPHABETIC";

    // No symbol defined: we just want to change the key type
    key <AE01>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
    key <AE02>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
    key <AE03>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
    key <AE04>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
    key <AE05>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
    key <AE06>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
    key <AE07>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
    key <AE08>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
    key <AE09>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
    key <AE10>	{ [ NoSymbol, NoSymbol, NoSymbol, NoSymbol ] };
};
EOF
sudo gsettings set org.gnome.desktop.input-sources xkb-options "['caps:ctrl_modifier']"

# Debloating
echo Debloat system apps?
read -rp "(Y/N): " should_debloat

if [[ "$should_debloat" == "Y" || "$should_debloat" == "y" ]]; then
  sudo apt remove gnome-contacts -y
  sudo apt remove gnome-weather -y
  sudo apt remove gnome-calendar -y
  sudo apt remove gnome-clocks -y
  sudo apt remove gnome-calculator -y
  sudo apt remove gnome-characters -y
  sudo apt remove gnome-maps -y
  sudo apt remove gnome-connections -y
  sudo apt remove gnome-tour -y
  sudo apt remove gnome-font-viewer -y
  sudo apt remove gnome-logs -y
  sudo apt remove gnome-sound-recorder -y
  sudo apt remove gnome-snapshot -y
  sudo apt remove shotwell -y
  sudo apt remove evolution -y
  sudo apt remove libreoffice* -y
  sudo apt remove debian-ref* -y
  sudo apt remove malcontent* -y
  sudo apt remove simple-scan -y
  sudo apt remove yelp -y
  sudo apt remove seahorse -y
  sudo apt remove im-config* -y
  sudo apt remove nm-connection-editor -y
  sudo apt remove baobab -y
  # Clean up
  sudo apt autoremove --purge -y
else
    echo aborted.
fi

# Flatpak install

echo Do you want to install Flatpak?
read -rp "(Y/N): " should_flatpak

if [[ "$should_flatpak" == "Y" || "$should_flatpak" == "y" ]]; then

    sudo apt install flatpak -y
    flatpak remote-add --if-not-exists flathub https://dl.flathub.org/repo/flathub.flatpakrepo

else
    echo aborted
fi

echo Done!
