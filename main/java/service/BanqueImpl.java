package service;
import java.util.LinkedHashMap;
import java.util.Map;
import corbaBanque.Compte;
import corbaBanque.IBanqueRemotePOA;
public class BanqueImpl extends IBanqueRemotePOA {

        private static final double TAUX_EUR_DT = 3.0;   // le cours utilise mt * 3
        private final Map<Integer, Compte> comptes = new LinkedHashMap<Integer, Compte>();

        @Override
        public synchronized void creerCompte(Compte cpte) {
            if (comptes.containsKey(cpte.code)) {
                System.out.println("[Serveur] Le compte " + cpte.code + " existe déjà.");
                return;
            }
            comptes.put(cpte.code, new Compte(cpte.code, cpte.solde));
            System.out.println("[Serveur] Compte créé : " + cpte.code);
        }

        @Override
        public synchronized void verser(float mt, int code) {
            Compte c = comptes.get(code);
            if (c == null || mt <= 0) { System.out.println("[Serveur] Versement refusé."); return; }
            c.solde += mt;
        }

        @Override
        public synchronized void retirer(float mt, int code) {
            Compte c = comptes.get(code);
            if (c == null || mt <= 0 || mt > c.solde) { System.out.println("[Serveur] Retrait refusé."); return; }
            c.solde -= mt;
        }

        @Override
        public synchronized Compte getCompte(int code) {
            Compte c = comptes.get(code);
            if (c == null) return new Compte(-1, 0f);      // une struct CORBA ne peut pas être null
            return new Compte(c.code, c.solde);
        }

        @Override
        public synchronized Compte[] getComptes() {
            return comptes.values().toArray(new Compte[0]);
        }

        @Override
        public double conversion(float mt) {
            return mt * TAUX_EUR_DT;
        }
    }

