package corbaServer;
import javax.naming.Context;
import javax.naming.InitialContext;
import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import service.BanqueImpl;
public class BanqueServer {

        public static void main(String[] args) {
            try {
                ORB orb = ORB.init(args, null);                                            // a
                POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA")); // b
                rootPOA.the_POAManager().activate();                                       // b
                Context ctx = new InitialContext();                                        // c
                BanqueImpl od = new BanqueImpl();                                          // d
                ctx.rebind("BK", rootPOA.servant_to_reference(od));                        // e
                System.out.println("Serveur Banque CORBA prêt (nom : BK).");
                orb.run();                                                                 // f
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

