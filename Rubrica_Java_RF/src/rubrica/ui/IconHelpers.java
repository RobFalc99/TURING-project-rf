package rubrica.ui;

import javax.swing.ImageIcon;

public final class IconHelpers {

    private IconHelpers() {}

    static ImageIcon caricaIcona(String path) {
        java.net.URL url = IconHelpers.class.getResource(path);
        return url != null ? new ImageIcon(url) : null;
    }

}
