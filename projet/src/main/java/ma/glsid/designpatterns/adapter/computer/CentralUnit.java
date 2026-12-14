package ma.glsid.designpatterns.adapter.computer;

import ma.glsid.designpatterns.adapter.contract.VGA;

/** L'ordinateur ne connait que le contrat VGA. */
public final class CentralUnit {
    private VGA display;

    public void setVGA(VGA display) {
        this.display = display;
    }

    public void print(String message) {
        System.out.println("Unite centrale : envoi du message.");
        display.print(message);
    }
}
