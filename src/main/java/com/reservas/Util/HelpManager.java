package com.reservas.Util;

import javax.help.HelpBroker;
import javax.help.HelpSet;

public class HelpManager {

    private static HelpBroker hb;

    static {
        try {
            HelpSet hs = new HelpSet(null,
                    HelpManager.class.getResource("/help/help_set.hs"));
            hb = hs.createHelpBroker();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void mostrarAyuda() {
        hb.setDisplayed(true);
    }
}
