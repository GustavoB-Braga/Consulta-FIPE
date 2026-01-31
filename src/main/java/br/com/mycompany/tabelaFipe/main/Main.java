package br.com.mycompany.tabelaFipe.main;

import br.com.mycompany.tabelaFipe.model.*;
import br.com.mycompany.tabelaFipe.service.ApiQuery;
import br.com.mycompany.tabelaFipe.service.ConvertsData;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    private Scanner sc = new Scanner(System.in);
    private ApiQuery query = new ApiQuery();
    private ConvertsData converter = new ConvertsData();
    private final String ADRESS = "https://parallelum.com.br/fipe/api/v1/";

    public void showMenu() {
        var options = """
                ______ ◄ OPÇÕES ► ______
                ► Carros
                ► Motos
                ► Caminhões
                _________________________
                """;
        System.out.println("\n" + options);
        System.out.println("Digite uma opção para descobrir o valor da FIPE: ");
        String vehicleType = sc.nextLine().toLowerCase();
        var json = query.getData(ADRESS + vehicleType + "/marcas/");
        List<BrandData> brands = converter.getData(json,
                new TypeReference<List<BrandData>>() {
                });
        brands.stream()
                .sorted(Comparator.comparing(BrandData::brandName))
                .forEach(System.out::println);//ASCII brand sorting

        System.out.println("Insira o código da marca para a seleção do modelo do veículo: ");
        String brandCode = sc.nextLine();
        var jsonModels = query.getData(ADRESS + vehicleType + "/marcas/" + brandCode + "/modelos");
        ModelsResponse models = converter.getData(jsonModels,
                new TypeReference<ModelsResponse>() {
                });
        models.models().stream()
                .sorted(Comparator.comparing(ModelData::descriptionModel))
                .forEach(System.out::println);

        System.out.println("Digite um trecho do nome do veículo para consulta: ");
        var vehicleGroup = sc.nextLine().toUpperCase();
        models.models().stream()
                .filter(m -> m.descriptionModel().toUpperCase().contains(vehicleGroup))
                .sorted(Comparator.comparing(ModelData::descriptionModel))
                .forEach(System.out::println);//ASCII brand sorting
        System.out.println("Digite o código do modelo para consultar valores: ");
        var vehicleCode = sc.nextLine();
        var jsonYears = query.getData(ADRESS + vehicleType + "/marcas/" + brandCode + "/modelos/" + vehicleCode + "/anos");
        List<YearsData> yearsDataList = converter.getData(jsonYears,
                new TypeReference<List<YearsData>>() {
                });

        List<VehicleData> vehicleDataList = new ArrayList<>();
        for (var y : yearsDataList) {
            String years = y.code();

            var jsonVehicle = query.getData(ADRESS + vehicleType + "/marcas/" + brandCode + "/modelos/" + vehicleCode + "/anos/" + years);

            VehicleData vehicleData = converter.getData(jsonVehicle,
                    new TypeReference<VehicleData>() {
                    });
            vehicleDataList.add(vehicleData);
        }
        vehicleDataList.forEach(System.out::println);

//        for (int i = 0; i < yearsDataList.size(); i++) {
//            var jsonVehicle = query.getData(ADRESS + vehicleType + "/marcas/" + brandCode + "/modelos/" + vehicleCode + "/anos/" + yearsDataList.get(i).code());
//            VehicleData vehicleData = converter.getData(jsonVehicle,
//                    new TypeReference<VehicleData>() {
//                    });
//            vehicleDataList.add(vehicleData);
//        }
//        vehicleDataList.forEach(System.out::println);


//        List<VehicleData> vehicleDataList = yearsDataList.stream()
//                .map(y -> {
//                    String years = y.code();
//                    var jsonVehicle = query.getData(ADRESS + vehicleType + "/marcas/" + brandCode + "/modelos/" + vehicleCode + "/anos/" + years);
//                    VehicleData vehicleData = converter.getData(jsonVehicle,
//                            new TypeReference<VehicleData>() {
//                            });
//                    return vehicleData;
//                }).collect(Collectors.toList());


    }
}
