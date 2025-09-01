package com.webhuong.project.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.webhuong.project.Impl.ImportService;
import com.webhuong.project.Impl.ImportThreadService;
import com.webhuong.project.converter.Fixture2Converter;
import com.webhuong.project.entity.Student;
import com.webhuong.project.entity.VenueEntity;
import com.webhuong.project.repository.Fixture2Repository;
import com.webhuong.project.repository.RepositoryStudent;
import com.webhuong.project.repository.VennuRepository;
@Component
public class ImportServiceImpl implements ImportService   {
	

	    @Autowired
		private Fixture2Repository fixture2Repository;
	
	    @Autowired
		private Fixture2Converter fixture2Converter;
	    
	    @Autowired
		private RepositoryStudent  repositoryStudent;
		
	    
	    
	@Override
	public void fixtureFull()   {
		try {
			
			
		//fixture2Converter.fixtureConverterDate("f=ft7");
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long j =  fixture2Repository.findByIdTrongKhoang(1900000,2850000).isPresent() ==false ? 1900000   : fixture2Repository.findByIdTrongKhoang(1900000,2850000).get().getId()  ; j>2850000; j--) {				
//					System.out.println("so thu tu" + j);
//						fixture2Converter.fixtureConverterOne(j) ;
//
//					}
//
//					
//				}
//			}).start();
//		
//			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long k =  fixture2Repository.findByIdTrongKhoang(2850000,2800000).isPresent() ==false ? 2850000   : fixture2Repository.findByIdTrongKhoang(2850000,2800000).get().getId()  ; k>2800000; k++) {				
//					System.out.println("so thu tu" + k);
//						fixture2Converter.fixtureConverterOne(k) ;
//	
//					}
//	
//				}
//					}).start();
////			
////
//   new Thread(new Runnable() {
//				public void run() {
//
//					for (long h = fixture2Repository.findByIdTrongKhoang(2800000,2750000).isPresent() ==false ? 2800000   : fixture2Repository.findByIdTrongKhoang(1700000,1750000).get().getId(); h>2750000; h++) {
//						System.out.println("so thu tu " + h);
//						fixture2Converter.fixtureConverterOne(h) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
////			
////			
//new Thread(new Runnable() {
//	public void run() {
////
//		for (long l =  fixture2Repository.findByIdTrongKhoang(2750000,2700000).isPresent() ==false ? 2750000   : fixture2Repository.findByIdTrongKhoang(2750000,2700000).get().getId()  ; l>2700000; l++) {				
//		System.out.println("so thu tu" + l);
//			fixture2Converter.fixtureConverterOne(l) ;
//		}
//
//			
//	}
//		}).start();
//////			
//
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long g = fixture2Repository.findByIdTrongKhoang(2700000,2650000).isPresent() ==false ? 2700000   : fixture2Repository.findByIdTrongKhoang(2700000,2650000).get().getId(); g>2650000; g++) {
//						System.out.println("so thu tu " + g);
//						fixture2Converter.fixtureConverterOne(g) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
////////			
////			
//////			
////////
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long m = fixture2Repository.findByIdTrongKhoang(2650000,2600000).isPresent() ==false ? 2650000   : fixture2Repository.findByIdTrongKhoang(2650000,2600000).get().getId(); m>2600000; m++) {
//						System.out.println("so thu tu " + m);
//						fixture2Converter.fixtureConverterOne(m) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
////
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long v = fixture2Repository.findByIdTrongKhoang(2600000,2550000).isPresent() ==false ? 2600000   : fixture2Repository.findByIdTrongKhoang(2600000,2550000).get().getId(); v>2550000; v++) {
//						System.out.println("so thu tu " + v);
//						fixture2Converter.fixtureConverterOne(v) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
////			
////			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long l = fixture2Repository.findByIdTrongKhoang(2550000,2500000).isPresent() ==false ? 2550000   : fixture2Repository.findByIdTrongKhoang(2550000,2500000).get().getId(); l>2500000; l++) {
//						System.out.println("so thu tu " + l);
//						fixture2Converter.fixtureConverterOne(l) ;
//						
//						
//					}
//
////				
//				}
//			}).start();
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long b = fixture2Repository.findByIdTrongKhoang(2000000,2050000).isPresent() ==false ? 2000001   : fixture2Repository.findByIdTrongKhoang(2000000,2050000).get().getId(); b<2050000; b++) {
//						System.out.println("so thu tu " + b);
//						fixture2Converter.fixtureConverterOne(b) ;
//						
//						
//					}
//
////				
//				}
//			}).start();
//			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long z = fixture2Repository.findByIdTrongKhoang(2050000,2100000).isPresent() ==false ? 2050001   : fixture2Repository.findByIdTrongKhoang(2050000,2100000).get().getId(); z<2100000; z++) {
//						System.out.println("so thu tu " + z);
//						fixture2Converter.fixtureConverterOne(z) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
//			
//			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long d = fixture2Repository.findByIdTrongKhoang(2100000,2150000).isPresent() ==false ? 2100001   : fixture2Repository.findByIdTrongKhoang(2100000,2150000).get().getId(); d<2150000; d++) {
//						System.out.println("so thu tu " + d);
//						fixture2Converter.fixtureConverterOne(d) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
//////			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long w = fixture2Repository.findByIdTrongKhoang(2150000,2200000).isPresent() ==false ? 2150001   : fixture2Repository.findByIdTrongKhoang(2150000,2200000).get().getId(); w<2200000; w++) {
//						System.out.println("so thu tu " + w);
//						fixture2Converter.fixtureConverterOne(w) ;
//						
//						
//					}
//
////
//				
//				}
//			}).start();
//			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long p = fixture2Repository.findByIdTrongKhoang(2200000,2250000).isPresent() ==false ? 2200001   : fixture2Repository.findByIdTrongKhoang(2200000,2250000).get().getId(); p<2250000; p++) {
//						System.out.println("so thu tu " + p);
//						fixture2Converter.fixtureConverterOne(p) ;
//						
//						
//					}
//
////
//				
//				}
//			}).start();
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long u = fixture2Repository.findByIdTrongKhoang(2250000,2300000).isPresent() ==false ? 2250001   : fixture2Repository.findByIdTrongKhoang(2250000,2300000).get().getId(); u<2300000; u++) {
//						System.out.println("so thu tu " + u);
//						fixture2Converter.fixtureConverterOne(u) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
//			
//			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long c = fixture2Repository.findByIdTrongKhoang(2300000,2350000).isPresent() ==false ? 2300000   : fixture2Repository.findByIdTrongKhoang(2300000,2350000).get().getId(); c<2350000; c++) {
//						System.out.println("so thu tu " + c);
//						fixture2Converter.fixtureConverterOne(c) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
//			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long a = fixture2Repository.findByIdTrongKhoang(2350000,2400000).isPresent() ==false ? 2350001   : fixture2Repository.findByIdTrongKhoang(2350000,2400000).get().getId(); a<2400000; a++) {
//						System.out.println("so thu tu " + a);
//						fixture2Converter.fixtureConverterOne(a) ;
////						
//						
//					}
//
//				
//				}
//			}).start();
////			
//			
//			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long t = fixture2Repository.findByIdTrongKhoang(2400000,2450000).isPresent() ==false ? 2400001   : fixture2Repository.findByIdTrongKhoang(2400000,2450000).get().getId(); t<2450000; t++) {
//						System.out.println("so thu tu " + t);
//						fixture2Converter.fixtureConverterOne(t) ;
////						
//						
//					}
//
//				
//				}
//			}).start();
//			
//			
//			
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long h = fixture2Repository.findByIdTrongKhoang(2450000,2500000).isPresent() ==false ? 2450001   : fixture2Repository.findByIdTrongKhoang(2450000,2500000).get().getId(); h<2500000; h++) {
//						System.out.println("so thu tu " + h);
//						fixture2Converter.fixtureConverterOne(h) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
////
//			new Thread(new Runnable() {
//				public void run() {
//
//					for (long y = fixture2Repository.findByIdTrongKhoang(2500000,2550000).isPresent() ==false ? 2500000   : fixture2Repository.findByIdTrongKhoang(2500000,2550000).get().getId(); y<2550000; y++) {
//						System.out.println("so thu tu " + y);
//						fixture2Converter.fixtureConverterOne(y) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
//			
//			
//new Thread(new Runnable() {
//				public void run() {
//
//					for (long g = fixture2Repository.findByIdTrongKhoang(2550000,2600000).isPresent() ==false ? 2550001   : fixture2Repository.findByIdTrongKhoang(2550000,2600000).get().getId(); g<2600000; g++) {
//						System.out.println("so thu tu " + g);
//						fixture2Converter.fixtureConverterOne(g) ;
//						
//						
//					}
//
//				
//				}
//			}).start();
//			
			
       } catch (Exception e) {
           //handle exception that was thrown while trying to handle the intended exception. 
        }
//		
//		
		
		
		
	}




	

}
