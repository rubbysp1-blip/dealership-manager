package com.pluralsight.dealershipmanager.data;

import com.pluralsight.dealershipmanager.model.Contract;
import com.pluralsight.dealershipmanager.model.LeaseContract;
import com.pluralsight.dealershipmanager.model.SalesContract;
import com.pluralsight.dealershipmanager.model.Vehicle;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class ContractDataManager extends Contract {

    public ContractDataManager(LocalDate contractDate, Vehicle vehicleSold, String customerEmail, String customerName) {
        super(contractDate, vehicleSold, customerEmail, customerName);
    }

    public void saveContract(Contract contract){
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("contracts.csv", true));

            String formattedDate = contract.getContractDate().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String email = contract.getCustomerEmail();
            String name = contract.getCustomerName();
            String vehicleSold = contract.getVehicleSold().toCSV();

            if (contract instanceof SalesContract salesContract) {
                bufferedWriter.write("SALE| " + formattedDate + name + email + vehicleSold + salesContract.toCSV() + "\n");
            }
            if (contract instanceof LeaseContract leaseContract) {
                System.out.print("LEASE| " + formattedDate + name + email + vehicleSold + leaseContract.toCSV() + "\n");
            }


        } catch (IOException e){
            System.out.println("Unable to save information to file.");
        }
    }

    @Override
    public BigDecimal getTotalPrice() {
        return null;
    }

    @Override
    public BigDecimal getMonthlyPayment() {
        return null;
    }
}
