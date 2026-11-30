package com.pluralsight.dealershipmanager.data;

import com.pluralsight.dealershipmanager.model.Contract;
import com.pluralsight.dealershipmanager.model.LeaseContract;
import com.pluralsight.dealershipmanager.model.Vehicle;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ContractDataManagerTest {

    @Test
    public void saveContract_shouldSaveContracts(){
        //2021|Chevrolet|Silverado|truck|Black|2750|31995.00|15997.50|2239.65|18237.15|538.43
        LocalDate contractDate = LocalDate.ofEpochDay(20210928);
        Vehicle vehicle = new Vehicle(new BigDecimal("31995.00"), 2750, "Black", "truck", "Silverado", "Chevrolet", 2021, 37846);
        LeaseContract leaseContract = new LeaseContract( contractDate, vehicle, "Charles@texas.com","Charles Westly");
        ContractDataManager contractDataManager = new ContractDataManager(contractDate, vehicle, "Charles@texas.com","Charles Westly");
        String contract = "LEASE|20210928|Charles Westly|Charles@texas.com|37846|2021|Chevrolet|Silverado|truck|Black|2750|31995.00|15997.50|2239.65|18237.15|538.43";
        contractDataManager.saveContract(leaseContract);
        //assertEquals(contract, contractDataManager.saveContract(leaseContract));
    }

}