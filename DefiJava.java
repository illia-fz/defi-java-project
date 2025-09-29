import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;
import org.web3j.crypto.Credentials;

public class DefiJava {
    public static void main(String[] args) throws Exception {
        Web3j web3 = Web3j.build(new HttpService("https://mainnet.infura.io/v3/YOUR-INFURA-PROJECT-ID"));
        System.out.println("Connected to Ethereum network");
        String clientVersion = web3.web3ClientVersion().send().getWeb3ClientVersion();
        System.out.println("Client version: " + clientVersion);
    }
}
