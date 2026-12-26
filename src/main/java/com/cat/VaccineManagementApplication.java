package com.cat;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.cat.model.VaccineDetails;
import com.cat.service.VaccineMngmtService;

@SpringBootApplication
public class VaccineManagementApplication {

	public static void main(String[] args) 
	{
		ConfigurableApplicationContext context = SpringApplication.run(VaccineManagementApplication.class, args);
		VaccineMngmtService service = context.getBean(VaccineMngmtService.class);
		
		
		//save()
//		VaccineDetails vc= new VaccineDetails();
//		vc.setId(1L);
//		vc.setVacccineName("COVID-19");
//		vc.setVaccineCompany("BioNTech");
//		vc.setPrice(1755.0);
//		System.out.println(service.registerVaccine(vc));
		
		
		//saveAll()
//		VaccineDetails vc1=new VaccineDetails(2L,"Covishield","Serum Institute of India",1200.0);
//		
//		
//		VaccineDetails vc2=new VaccineDetails(3L,"Covaxin","Bharat Biotech",680.0);
//		
//		VaccineDetails vc3=new VaccineDetails(4L,"Hepatitis B","GlaxoSmithKline",2155.0);
//		
//		List<VaccineDetails> list=new ArrayList<>();
//		list.add(vc1);
//		list.add(vc2);
//		list.add(vc3);
//		
//		System.out.println(service.registerInBatch(list));
		
		
		
		//count
//		Long count = service.getVaccineCount();
//		System.out.println("Number of vaccines added so far : "+count);
		
		
		//existsById()
//		Boolean status = service.checkAvailability(6L);
//		if(status)
//		{
//			System.out.println("Vaccine is available");
//		}
//		else
//		{
//			System.out.println("Vaccine is not available");
//		}
//		
		
		//findAll()
//		service.fetchAllDetails().forEach(vc->System.out.println(vc));
		
		
		//findAllById()
//		List<Long> idlist=new ArrayList<>();
//		idlist.add(1L);
//		idlist.add(2L);
//		idlist.add(3L);
//		Iterable<VaccineDetails> vcs = service.fetchAllDetailsById(idlist);
//		vcs.forEach(vc->System.out.println(vc));
		
		//findById()
//		Optional<VaccineDetails> optional=service.fetchById(6L);
//		if(optional.isPresent())
//		{
//			System.out.println(optional.get());
//		}
//		else
//		{
//			optional.orElseThrow(()->new IllegalArgumentException("Record is not present with given id"));
//		}
		
		
		//deleteById()
//		String status=service.removeVaccineById(8L);
//		System.out.println(status);
		
		
		//deleteById()
//		VaccineDetails vc=new VaccineDetails(5L,"HPV","Merck & Co.",4536.0);
//		String status=service.removeVaccineByObject(vc);
//		System.out.println(status);
		
		
		//deleteById()
//		List<Long> idlist=new ArrayList<>();
//		idlist.add(4L);
//		idlist.add(6L);
//		String status=service.removeVaccineByIds(idlist);
//		System.out.println(status);
		
		
		
		
		
		
		
		
		
		
	}

}
