package com.webhuong.project.controller;

//import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.Timer;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.transaction.Transactional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.google.api.client.util.Objects;
import com.webhuong.project.Impl.ImportService;
import com.webhuong.project.Impl.ImportTimerTask;
import com.webhuong.project.analysiGoal.FixtureGoal;
import com.webhuong.project.converter.Fixture2Converter;
import com.webhuong.project.converter.FixtureConverter;
//import com.webhuong.project.converter.FixtureConverter;
import com.webhuong.project.converter.LeaguesConverter;
import com.webhuong.project.converter.PlayerConverter;
import com.webhuong.project.converter.TeamConverter;
import com.webhuong.project.converter.TransferConverter;
import com.webhuong.project.entity.Student;
import com.webhuong.project.repository.BirthRepository;
import com.webhuong.project.repository.Fixture2Repository;
import com.webhuong.project.repository.FixtureRepository;
import com.webhuong.project.repository.Goal2Repository;
import com.webhuong.project.repository.LeagueRepository2;
import com.webhuong.project.repository.LeagueRepostitory;
import com.webhuong.project.repository.PlayerRepository;
import com.webhuong.project.repository.RepositoryStudent;
import com.webhuong.project.repository.SeasonRepository;
import com.webhuong.project.repository.Statistic2Repository;
import com.webhuong.project.repository.TeamRepository;
import com.webhuong.project.repository.TeamRepository2;
import com.webhuong.project.repository.TeamSeasonRepository;
import com.webhuong.project.service.CountryService;
import com.webhuong.project.service.LeagueService;
import com.webhuong.project.service.PlayerService;
import com.webhuong.project.service.TeamService;

import io.github.bonigarcia.wdm.WebDriverManager;
@Controller
@RequestMapping("/web/")
public class webController {
	@Autowired
	private TeamSeasonRepository teamSeasonRepository;
	@Autowired
	private LeagueService leagueService;
	@Autowired
	private CountryService countryService;
	@Autowired
	private SeasonRepository seasonRepository;

	@Autowired
	private FixtureRepository fixtureRepository;
	@Autowired
	private FixtureConverter fixtureConverter;

	@Autowired
	private LeaguesConverter leaguesConverter;

	@Autowired
	private LeagueRepostitory leagueRepostitory;

	@Autowired
	private TeamConverter teamConverter;

	@Autowired
	private TeamRepository teamRepository;

	@Autowired
	private PlayerConverter playerConverter;

	@Autowired
	private PlayerRepository playerRepository;

	@Autowired
	private TeamService teamService;

	@Autowired
	private BirthRepository birthRepository;

	@Autowired
	private PlayerService playerService;

	@Autowired
	private TransferConverter transferConverter;

	@Autowired
	private FixtureGoal fixtureGoal;

	@Autowired
	private com.webhuong.project.analysiCorner.FixtureCorner fixtureCorner;

	@Autowired
	private LeagueRepository2 leagueRepository2;

	@Autowired
	private TeamRepository2 teamRepository2;

	@Autowired
	private Fixture2Repository fixture2Repository;

	@Autowired
	private Goal2Repository goal2Repository;

	@Autowired
	private Statistic2Repository statistic2EntityRepository;
	
	@Autowired
	private Fixture2Converter fixture2Converter;
	
	@Autowired
	private ImportTimerTask  importTimerTask;
	
	
	@Autowired
	private RepositoryStudent  repositoryStudent;
	
	@Autowired
	private RepositoryStudent  repositoryStudent2;
	
	
	@Autowired
	private ImportService  importService;
	
	
	@Autowired
	private ImportDateFixtureServiceImpl  implDateFixtureServiceImpl;
	
	
	
	
	@RequestMapping(value = "/trang-chu", method = RequestMethod.GET)
	public ModelAndView homePage() {
		
	
	ModelAndView mav = new ModelAndView("views/home");
	
	
	
	
	
	
//	long minutes = TimeUnit.MINUTES.convert(3, TimeUnit.MINUTES);
//	 long micros = TimeUnit.MINUTES.toSeconds(minutes);
//	 
//	 System.out.println("so phut quy doi "+ micros);
//	 long micros1 = TimeUnit.MINUTES.toMicros(minutes);
//	 
	 
	 
//	System.setProperty("webdriver.gecko.driver","tessdata/geckodriver.exe");
//	FirefoxOptions options   = new FirefoxOptions();
//	//options.setHeadless(true);
//	WebDriver driver  = new FirefoxDriver();
//	driver.get("https://www.bongdalu198.com/match/live-" + String.valueOf(2810801));
//	 //driver.get("https://www.selenium.dev/selenium/web/window_switching_tests/page_with_frame.html");
//    driver.manage().window().maximize();
//    String currHandle=driver.getWindowHandle();
//    //assertNotNull(currHandle);
//    driver.findElement(By.linkText("Phân tích")).click();
    
    
  
	

//	
//    Object[] windowHandles=driver.getWindowHandles().toArray();
//    driver.switchTo().window((String) windowHandles[1]);
//    String title=driver.getTitle();
   // assertEquals("Simple Page",title);
   // driver.close();
//    
    

  //  if(driver.findElements(By.xpath("//table[@class='team-table-other oddsTable']/tbody/tr/td")).size() > 0)
//	    {
//	    			     List<String>    odd 	= driver.findElement(By.xpath("//table[@class='team-table-other oddsTable']/tbody")).findElements(By.tagName("tr")).get(0).findElements(By.tagName("th")).stream()
//	    					.map(e -> e.getAttribute("innerHTML"))
//	    					.collect(Collectors.toList());
//	    		
//
//	    		 List<String> odd2	= driver.findElement(By.xpath("//table[@class='team-table-other oddsTable']")).findElements(By.tagName("tr")).get(3).findElements(By.tagName("td")).stream()
//	    					.map(e -> e.getAttribute("innerHTML"))
//	    					.collect(Collectors.toList()); //
//	    }
		
		
//		WebDriverManager.firefoxdriver().setup();
//		FirefoxOptions options   = new FirefoxOptions();
//		options.setHeadless(true);
//		WebDriver driver  = new FirefoxDriver(options);
//		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//		 List<Long> ids = new ArrayList<>();
//		   String date ="f=sc7";
//			if(date.equals(""))
//			{
//				driver.get("https://www.bongdalu118.com/");
//				 driver.manage().window().maximize();
//				    WebElement checkInput=driver.findElement(By.id("li_ShowAll"));
//			       checkInput.click();
//			       ids = driver.findElements(By.xpath("//tr[@class='tds']")).stream()
//							.map(element1 -> element1.getAttribute("id")).map(e -> e.substring(4, e.length())).map(e -> Long.parseLong(e))
//							.collect(Collectors.toList());
//			       System.out.println();
//			}else
//			{
//				driver.get("https://www.bongdalu118.com/lich-thi-dau?"+date);
//				 driver.manage().window().maximize();
//				    WebElement checkInput=driver.findElement(By.id("li_ShowAll"));
//			       checkInput.click();
//			     ids = driver.findElements(By.xpath("//tr[@class='b2']")).stream()
//							.map(element1 -> element1.getAttribute("id")).map(e -> e.substring(4, e.length())).map(e -> Long.parseLong(e))
//							.collect(Collectors.toList());
//			    
//			}
//		
		
		//WebDriverManager.firefoxdriver().setup();
//		WebDriver driver = new HtmlUnitDriver();
//		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//		driver.get("https://live.bongdalu108.com/lich-thi-dau");
//	    driver.manage().window().maximize();
//	    List<Long> ids = driver.findElements(By.xpath("//tr[@class='b2']")).stream()
//				.map(element1 -> element1.getAttribute("id")).map(e -> e.substring(4, e.length())).map(e -> Long.parseLong(e))
//				.collect(Collectors.toList());
//		
	
	 
   //  System.out.println("dinh trung nghia" +output);
     
     
     
//		Student s = new Student() ;
//		s.setCategory("nghia");
//		s.setName("trung");
//		
//	    repositoryStudent.save(s) ;
//		
	//fixture2Converter.fixtureConverterWeek();
		
//		MyThread myThread = new MyThread() ;
//		myThread.start();
		
		
//		for (long i = 8993+1; i < 100000; i++) {
//			//fixtureConverterOne(ids.get(i)) ;
			fixture2Converter.fixtureConverterDate("f=ft1") ;
//			System.out.println("hàm đã dc chạy" + i );
//		}

		//fixtureGoal.getFixturewGhiBan(0, null) ;
		
	// List<FixtureDto>  abc1 =	fixtureGoal.getFixturewAll( 12,"2024-04-18",1, 4);
//
//		new Thread(new Runnable() {
//			public void run() {
//
//				for (long i = 1; i<1000; i++) {
//					
//					repositoryStudent.save(new Student(i, "a", "b")) ;
//					System.out.println("so thu tu" + i);
//					try {
//						Thread.sleep(5000);
//					} catch (InterruptedException e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//				}
//
//					
//			}
//		}).start();
//		
//
//		new Thread(new Runnable() {
//			public void run() {
//
//				for (long j = 1001; j<2000; j++) {
//					repositoryStudent.save(new Student(j, "a", "b")) ;
//					System.out.println("so thu tu " + j);
//					try {
//						Thread.sleep(5000);
//					} catch (InterruptedException e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//				}
//
//			}
//		}).start();
//		
		//List<FixtureEntity2> fixtureEntity =	fixture2Repository.getTranDauThanhTich( "2024-04-18" , 0) ;
	    //fixture2Converter.fixtureConverterDate("f=ft0") ;
	 
		//,2423580l,2532019l,2423574l,2423572l ,2423567l ,2423561l,2423558l,2423557l,2423463l,2423431l,2271601l 2630830l
		//List<Long> ids = Arrays.asList(2423580l,2532019l,2423574l,2423572l ,2423567l ,2423561l,2423558l,2423557l,2423463l,2423431l,2271601l, 2630830l ) ;
		//List<Long> ids = Arrays.asList(2423561l) ;

		//String date = "18/04/2024"
     
//		String strDate =null ;
//		try {
//			 SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
//			 Date  date = formatter.parse("18/04/2024");
//			 SimpleDateFormat formatterString = new SimpleDateFormat("yyyy-MM-dd");
//			  strDate = formatterString.format(date);
//			
//		} catch (ParseException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
      //  String strDate = formatter.format(date);
        //System.out.println(strDate);
		//List<Long> ids = Arrays.asList(2423580l) ;
//		
    // List<Long> ids = Arrays.asList(2271601l, 2271486l,2031306l, 1972257l, 1898614l, 1860066l ,1860051l, 1731250l, 1731187l, 1694960l) ;
//		 long a = fixture2Repository.getFixtureEnd().getId() + 1;
////		 
// 	for (int i = 0; i < ids.size(); i++) {
////			
//		 fixture2Converter.fixtureConverterOne(ids.get(i)) ;
//				}
//	 
	
	 //WebDriverManager.firefoxdriver().setup();
	
//		FirefoxOptions options   = new FirefoxOptions();
//		//options.setHeadless(true);
//		WebDriver driver  = new FirefoxDriver();
//		driver.get("https://www.bongdalu198.com/match/live-" + String.valueOf(2850900));
//		 //driver.get("https://www.selenium.dev/selenium/web/window_switching_tests/page_with_frame.html");
//		 By existingElement = By.xpath("//ul[@class='stat']"); 
//		 Boolean isPresent = driver.findElements(By.xpath("//ul[@class='stat']")).size() > 0;
//		 System.out.println("ket qua day " + isPresent);
////		 
//	  if(driver.findElements(By.xpath("//ul[@class='stat']")).size() > 0)
//	  {
//		 System.out.println("thanh cong");
//	  }else
//	  {
//		  System.out.println(" that bai");
//	  }
////		
	
		        
		return mav ;
	    
	}
	public boolean isElementPresent(By locatorKey, WebDriver driver) {
		try {
			Boolean isPresent = driver.findElements(locatorKey).size() > 0;
			return true;
		} catch (NoSuchElementException e) {
			
		}
		return false;
	}
	
	    @PostConstruct
	    @Transactional
		public void runTask() {
			
			Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
			System.out.println("error running thread 1 " + calendar.getTime());
			//calendar.set(Calendar.DAY_OF_WEEK, Calendar.DAY_OF_MONTH);
//			calendar.set(Calendar.HOUR_OF_DAY, 00);
//			calendar.set(Calendar.MINUTE, 00);
//			calendar.set(Calendar.SECOND, 0);
//			calendar.set(Calendar.MILLISECOND, 0);

		

			Timer time = new Timer(); // Instantiate Timer Object

			// Start running the task on Monday at 15:40:00, period is set to 8 hours
			// if you want to run the task immediately, set the 2nd parameter to 0
			//TimeUnit.HOURS.toMinutes(20) chạy trong 20mm giấy
			
			//time.schedule(new CustomTask(), 1000,60*60*1000);
		//time.schedule(new CustomTask(), calendar.getTime(),  TimeUnit.SECONDS.toMillis(300000));
			
          
			//time.schedule(importTimerTask,calendar.getTime());
	  	// time.schedule(importDateTimerTask,calendar.getTime() );
				
		//	time.schedule(new CustomTask(),calendar.getTime() );
//			long days = TimeUnit.DAYS.MINUTES.convert(96, TimeUnit.HOURS);
//			long s1 = TimeUnit.DAYS.MINUTES.convert(96, TimeUnit.MICROSECONDS);
//			 long micros = TimeUnit.DAYS.toMicros(1);
//			 long s = TimeUnit.SECONDS.toMillis(10);
//			System.out.println(s );
			
			
			
		}
	
	
	
	@RequestMapping(value = "/decorators", method = RequestMethod.GET)
	public ModelAndView web() {
		ModelAndView mav = new ModelAndView("decorators/web/web");

		return mav;

	}

	@RequestMapping(value = "/trang-chu/phantich", method = RequestMethod.GET)
	public ModelAndView trangPhanTich() {
		ModelAndView mav1 = new ModelAndView("views/abc");

		return mav1;
	}


}
