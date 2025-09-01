package com.webhuong.project.converter;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.google.api.client.util.DateTime;
import com.webhuong.project.entity.AwayEntity;
import com.webhuong.project.entity.FixtureEntity2;
import com.webhuong.project.entity.GoalEntity2;
import com.webhuong.project.entity.HomeEntity;
import com.webhuong.project.entity.LeagueEntity2;
import com.webhuong.project.entity.SeasonEntity;
import com.webhuong.project.entity.Statistic2Entity;
import com.webhuong.project.entity.TeamEntity2;
import com.webhuong.project.entity.TranDauID;
import com.webhuong.project.repository.AwayRepository;
import com.webhuong.project.repository.BetRepository;
import com.webhuong.project.repository.Fixture2Repository;
import com.webhuong.project.repository.Goal2Repository;
import com.webhuong.project.repository.HomeRepository;
import com.webhuong.project.repository.LeagueRepository2;
import com.webhuong.project.repository.Statistic2Repository;
import com.webhuong.project.repository.TeamRepository2;
import com.webhuong.project.repository.TranDauRepository;
import com.webhuong.project.repository.ValueRepository;

import io.github.bonigarcia.wdm.WebDriverManager;

@Component
public class Fixture2Converter {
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
	private TranDauRepository tranDauRepository;

	@Autowired
	private Fixture2Repository fixture2Repository2;

	@Autowired
	private BetRepository betRepository;

	@Autowired
	private ValueRepository valueRepository;

	@Autowired
	private HomeRepository homeRepository;

	@Autowired
	private AwayRepository awayRepository;

	public void fixtureConverter() {

		Long id = fixture2Repository2.findTopByOrderByIdDesc().getId();

		for (Long i = fixture2Repository2.findTopByOrderByIdDesc().getId(); i < 2568913l; i++) {
			fixtureConverterOne(i);
		}

	}

	public void fixtureId() {
		for (Long i = 700l; i < 100000l; i++) {
			URL url;
			try {

				url = new URL("https://www.bongdalu198.com/match/live-" + String.valueOf(i));
				HttpURLConnection huc = (HttpURLConnection) url.openConnection();
				int responseCode = huc.getResponseCode();

				if (responseCode != 404) {
					TranDauID tranDauID = new TranDauID();
					tranDauID.setId(i);

					tranDauRepository.save(tranDauID);
				}

			} catch (Exception e) {
				// TODO: handle exception
			}
		}

	}

	public void fixtureConverterWeek() {

		List<String> listDate = Arrays.asList("f=sc7");

		for (int i = 0; i < listDate.size(); i++) {
			fixtureConverterDate(listDate.get(i));
		}

	}

	public void fixtureConverterDate(String date) {
		System.setProperty("webdriver.gecko.driver","tessdata/geckodriver.exe");
		//WebDriverManager.firefoxdriver().setup();
		//System.setProperty("webdriver.chrome.driver","tessdata/chromedriver.exe");
		// System.setProperty("webdriver.gecko.driver","/usr/local/bin/geckodriver");
		FirefoxOptions options = new FirefoxOptions();
		options.setHeadless(true);
		WebDriver driver = new FirefoxDriver(options);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		List<Long> ids = new ArrayList<>();
		if (date.equals("")) {
			driver.get("https://live.bongdalu198.com/");
			driver.manage().window().maximize();
			WebElement checkInput = driver.findElement(By.id("li_ShowAll"));
			checkInput.click();
			ids = driver.findElements(By.xpath("//tr[@class='tds']")).stream()
					.map(element1 -> element1.getAttribute("id")).map(e -> e.substring(4, e.length()))
					.map(e -> Long.parseLong(e)).collect(Collectors.toList());
		} else {
			driver.get("https://live.bongdalu198.com/lich-thi-dau?" + date);
			driver.manage().window().maximize();
			WebElement checkInput = driver.findElement(By.id("li_ShowAll"));
			checkInput.click();
			ids = driver.findElements(By.xpath("//tr[@class='b2']")).stream()
					.map(element1 -> element1.getAttribute("id")).map(e -> e.substring(4, e.length()))
					.map(e -> Long.parseLong(e)).collect(Collectors.toList());
		}


		System.out.println("ket qua da f");

		for (int i = 0; i < ids.size(); i++) {
			Long id = ids.get(i);

			fixtureConverterOne(ids.get(i));
		//	 driver.findElement(By.linkText("Phân tích")).click();
			List<Long> tranDauDoiDau = driver.findElements(By.xpath("//table[@class='team-table-other']/tbody/tr")).stream()
					.map(e1 -> e1.getAttribute("index")).filter(s -> s != null).map(e -> Long.parseLong(e)).collect(Collectors.toList());
			
			List<Long> tranDauHome = driver.findElements(By.xpath("//table[@class='team-table-home']/tbody/tr")).stream()
					.map(e1 -> e1.getAttribute("index")).filter(s -> s != null).map(e -> Long.parseLong(e)).collect(Collectors.toList());
			
			List<Long> tranDauAway = driver.findElements(By.xpath("//table[@class='team-table-guest']/tbody/tr")).stream()
					.map(e1 -> e1.getAttribute("index")).filter(s -> s != null).map(e -> Long.parseLong(e)).collect(Collectors.toList());
			
			
		}

	}
	
	public List<Long> mangIdMotNgay(String date)
	{
		
		FirefoxOptions options = new FirefoxOptions();
		options.setHeadless(true);
		WebDriver driver = new FirefoxDriver(options);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		List<Long> ids = new ArrayList<>();
		if (date.equals("")) {
			driver.get("https://live.bongdalu198.com/");
			driver.manage().window().maximize();
			WebElement checkInput = driver.findElement(By.id("li_ShowAll"));
			checkInput.click();
			ids = driver.findElements(By.xpath("//tr[@class='tds']")).stream()
					.map(element1 -> element1.getAttribute("id")).map(e -> e.substring(4, e.length()))
					.map(e -> Long.parseLong(e)).collect(Collectors.toList());
		} else {
			driver.get("https://live.bongdalu198.com/lich-thi-dau?" + date);
			driver.manage().window().maximize();
			WebElement checkInput = driver.findElement(By.id("li_ShowAll"));
			checkInput.click();
			ids = driver.findElements(By.xpath("//tr[@class='b2']")).stream()
					.map(element1 -> element1.getAttribute("id")).map(e -> e.substring(4, e.length()))
					.map(e -> Long.parseLong(e)).collect(Collectors.toList());
		}


		return ids;
	}
	
	

	public void fixtureConverterOne(Long i) {

		URL url;
		try {
			url = new URL("https://live.bongdalu800.com/match/live-" + String.valueOf(i));
			HttpURLConnection huc = (HttpURLConnection) url.openConnection();
			int responseCode = huc.getResponseCode();

			if (responseCode != 404) {
				//WebDriverManager.firefoxdriver().setup();
				 //System.setProperty("webdriver.gecko.driver","/usr/local/bin/geckodriver");
				System.setProperty("webdriver.gecko.driver","tessdata/geckodriver.exe");
				FirefoxOptions options = new FirefoxOptions();
				options.setHeadless(true);
				WebDriver driver = new FirefoxDriver(options);
				driver.get("https://www.bongdalu198.com/match/live-" + String.valueOf(i));
				driver.manage().window().maximize();

				WebElement homeDocument = driver.findElement(By.xpath("//div[@class='home']"));

				WebElement awayDocument = driver.findElement(By.xpath("//div[@class='guest']"));
				WebElement leagueDocument = driver.findElement(By.xpath("//div[@class='row']"));

				// String league = leagueDocument.findElement(By.className("LName")).getText();
				String league = driver.findElements(By.className("off")).get(1).getText();
				String homeTeam = homeDocument.findElement(By.className("sclassName")).getText();

				String awayTeam = awayDocument.findElement(By.className("sclassName")).getText();

				String logoHomeNew = driver.findElement(By.xpath("//div[@class='home']//img")).getAttribute("src");

				StringBuilder builder = new StringBuilder(logoHomeNew);

				String logoAwayNew = driver.findElement(By.xpath("//div[@class='guest']//img")).getAttribute("src");

				StringBuilder builder2 = new StringBuilder(logoAwayNew);

				List<WebElement> goal = driver.findElements(By.xpath("//div[@class='score']"));
				FixtureEntity2 fixtureEntity2 = new FixtureEntity2();

				String dateFixture1 = driver.findElement(By.xpath("//span[@class='time']")).getAttribute("data-t");

				Optional<LeagueEntity2> fEntity2 = leagueRepository2.findByName(league);
				LeagueEntity2 leagueEntity2 = new LeagueEntity2();
				if (fEntity2.isPresent() == false) {

					leagueEntity2.setName(league);

					leagueRepository2.save(leagueEntity2);
				}

				TeamEntity2 home = new TeamEntity2();
				if (teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).isPresent() == false) {
					home.setLogo(logoHomeNew);
					home.setName(homeTeam);
					home.getLeagues().add(leagueRepository2.findByName(league).get());
					teamRepository2.save(home);
				}
				TeamEntity2 away = new TeamEntity2();
				if (teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).isPresent() == false) {
					away.setLogo(logoAwayNew);
					away.setName(awayTeam);
					away.getLeagues().add(leagueRepository2.findByName(league).get());
					teamRepository2.save(away);
				}

//	 	    				 Bet bet  = null ;
//		                        ValueEntity valueEntity= null; ;	
//		                        ValueEntity valueEntity2 = null; ;	
//			    				if(betRepository.findByName(odd.get(2)).isPresent() == false)
//			    				{
//			    					bet = new Bet(odd.get(2)) ;
//			    					betRepository.save(bet);	
//			    				}
//			    				if(betRepository.findByName(odd.get(4)).isPresent() == false)
//			    				{
//			    					bet = new Bet(odd.get(4)) ;
//			    					betRepository.save(bet);
//			    				}

				HomeEntity homeEntity = new HomeEntity();
				if (homeRepository.findByTeam(teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get())
						.isPresent() == false) {

					homeEntity.setTeam(teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get());

					homeRepository.save(homeEntity);
				}

				AwayEntity awayEntity = new AwayEntity();
				if (awayRepository.findByTeam(teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get())
						.isPresent() == false) {

					awayEntity.setTeam(teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get());

					awayRepository.save(awayEntity);
				}

				if (fixture2Repository.findById(i).isPresent() == false) {

					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("M/d/yyyy h:mm:ss a");
					OffsetDateTime date = LocalDateTime.parse(dateFixture1, dtf).atZone(ZoneId.of("UTC"))
							.toOffsetDateTime();
					String ngay =	 date.toString() ;
//			    					DateTime jodatime = dtf.parseDateTime(date);
//					SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy", Locale.ENGLISH);
//					String nghia = dtf.format(date);
//					System.out.println("dinh trung nghia " + nghia);
					fixtureEntity2.setCreateddate(date);

					if (!teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get().getLogo()
							.equals(teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get().getLogo()))
//				    					{
						fixtureEntity2.getTeams().add(teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get());
					fixtureEntity2.getTeams().add(teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get());
//				    					}

					fixtureEntity2.setId(i);

					fixtureEntity2.setHomeEntity(homeRepository
							.findByTeam(teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get()).get());
					fixtureEntity2.setAwayEntity(awayRepository
							.findByTeam(teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get()).get());
					fixtureEntity2.setLeagueEntity2(leagueRepository2.findByName(league).get());

					// fixtureEntity2.getBets().add(betRepository.findByName(odd.get(2)).get());
					// fixtureEntity2.getBets().add(betRepository.findByName(odd.get(4)).get());
					fixture2Repository.save(fixtureEntity2);
				}
				GoalEntity2 goalsEntityHome = new GoalEntity2();

				Optional<GoalEntity2> goalEntityHome = goal2Repository.findByFixtureAndTeam(
						fixture2Repository.getOne(i), teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get());

				if (goalEntityHome.isPresent() == false) {
					if (goal.size() > 0) {
						goalsEntityHome.setGoal_time(Integer.parseInt(goal.get(0).getText()));
					}
					goalsEntityHome.setHomeEntity(homeRepository
							.findByTeam(teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get()).get());
					goalsEntityHome.setTeam(teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get());
					goalsEntityHome.setFixture(fixture2Repository.getOne(i));
					goal2Repository.save(goalsEntityHome);
				}
//			    		
				GoalEntity2 goalsEntityAway = new GoalEntity2();
				Optional<GoalEntity2> goalEntityAway = goal2Repository.findByFixtureAndTeam(
						fixture2Repository.getOne(i), teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get());

				if (goalEntityAway.isPresent() == false) {
					if (goal.size() > 0) {
						goalsEntityAway.setGoal_time(Integer.parseInt(goal.get(1).getText()));
					}
					goalsEntityAway.setAwayEntity(awayRepository
							.findByTeam(teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get()).get());
					goalsEntityAway.setTeam(teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get());
					goalsEntityAway.setFixture(fixture2Repository.getOne(i));
					goal2Repository.save(goalsEntityAway);
				}

				// fixture2Repository.save(fixtureEntity2);

//		    				if(valueRepository.findByBetAndFixture(betRepository.findByName(odd.get(2)).get() ,fixture2Repository.findById(i).get()).size() < 2 )
//			    				{
//			    					valueEntity = new ValueEntity() ;
//			    					//valueEntity.setBet(betRepository.findByName(odd.get(2)).get());
//				    				valueEntity.setFixture(fixture2Repository.findById(i).get());
//				    				valueEntity.setOdd(odd2.get(3));
//				    				valueEntity.setValue(odd2.get(2));
//				    				valueRepository.save(valueEntity) ;	
//				    				
//				    				valueEntity2 = new ValueEntity() ;
//			    					//valueEntity2.setBet(betRepository.findByName(odd.get(2)).get());
//				    				valueEntity2.setFixture(fixture2Repository.findById(i).get());
//				    				valueEntity2.setOdd(odd2.get(3));
//				    				valueEntity2.setValue(odd2.get(4));
//				    				valueRepository.save(valueEntity2) ;
//			    				}
//			    				
//			    				if(valueRepository.findByBetAndFixture(betRepository.findByName(odd.get(4)).get() ,fixture2Repository.findById(i).get()).size() <2 )
//			    				{
//			    					valueEntity = new ValueEntity() ;
//			    					//valueEntity.setBet(betRepository.findByName(odd.get(4)).get());
//				    				valueEntity.setFixture(fixture2Repository.findById(i).get());
//				    				valueEntity.setOdd(odd2.get(15));
//				    				valueEntity.setValue(odd2.get(14));
//				    				valueRepository.save(valueEntity) ;	
//				    				
//				    				valueEntity2 = new ValueEntity() ;
//			    					//valueEntity2.setBet(betRepository.findByName(odd.get(4)).get());
//				    				valueEntity2.setFixture(fixture2Repository.findById(i).get());
//				    				valueEntity2.setOdd(odd2.get(15));
//				    				valueEntity2.setValue(odd2.get(16));
//				    				valueRepository.save(valueEntity2) ;
//			    				}	
				// driver.quit();
				// }else
//		    			    {
//		    			    	Optional<LeagueEntity2> fEntity2 = leagueRepository2.findByName(league);
//		 	    				if (fEntity2.isPresent() == false) {
//		 	    					LeagueEntity2 leagueEntity2 = new LeagueEntity2();
//		 	    					leagueEntity2.setName(league);
//
//		 	    					leagueRepository2.save(leagueEntity2);
//		 	    				}
//		 	    				TeamEntity2 home = new TeamEntity2();
//		 	    				if (teamRepository2.findByName(homeTeam).isPresent() == false) {
//		                            home.setLogo(logoHome);
//		 	    					home.setName(homeTeam);
//		 	    					home.getLeagues().add(leagueRepository2.findByName(league).get());
//		 	    					teamRepository2.save(home);
//		 	    				}
//		 	    				TeamEntity2 away = new TeamEntity2();
//		 	    				if (teamRepository2.findByName(awayTeam).isPresent() == false) {
//		 	    					away.setLogo(logoAway);
//		 	    					away.setName(awayTeam);
//		 	    					away.getLeagues().add(leagueRepository2.findByName(league).get());
//		 	    					teamRepository2.save(away);
//		 	    				}
//		 	    				HomeEntity homeEntity = new HomeEntity() ;
//			    				if (homeRepository.findByTeam(teamRepository2.findByName(homeTeam).get()).isPresent() == false) {
//
//			    					homeEntity.setTeam(teamRepository2.findByName(homeTeam).get()) ;
//			    					
//			    					homeRepository.save(homeEntity);
//			    				}
//			    			
//			    				
//			    				AwayEntity awayEntity = new AwayEntity() ;
//			    				if (awayRepository.findByTeam(teamRepository2.findByName(awayTeam).get()).isPresent() == false) {
//
//			    					awayEntity.setTeam(teamRepository2.findByName(awayTeam).get()) ;
//			    					
//			    		
//			    					awayRepository.save(awayEntity);
//			    				}
//		 	    				
//		    			    	
//		    			    	if (fixture2Repository.findById(i).isPresent() == false) {
//
//			    					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("M/d/yyyy h:mm:ss a");
//			    					OffsetDateTime date = LocalDateTime.parse(dateFixture1, dtf).atZone(ZoneId.of("UTC"))
//			    							.toOffsetDateTime();
//			    					fixtureEntity2.setCreateddate(date);
//			    					fixtureEntity2.getTeams().add(teamRepository2.findByName(homeTeam).get());
//			    					fixtureEntity2.getTeams().add(teamRepository2.findByName(awayTeam).get());
//			    					fixtureEntity2.setId(i);
//			    				HomeEntity teamEntity3 =	homeRepository.findByTeam(teamRepository2.findByName(homeTeam).get()).get();
//			    					 fixtureEntity2.setHomeEntity(homeRepository.findByTeam(teamRepository2.findByName(homeTeam).get()).get()) ;
//			    				    fixtureEntity2.setAwayEntity(awayRepository.findByTeam(teamRepository2.findByName(awayTeam).get()).get()) ;
//			    					
//			    					fixture2Repository.save(fixtureEntity2);
//			    				}
//		    			    	GoalEntity2 goalsEntityHome = new GoalEntity2();
//
//			    				Optional<GoalEntity2> goalEntityHome = goal2Repository.findByFixtureAndTeam(fixture2Repository.getOne(i), teamRepository2.findByName(homeTeam).get());
//
//			    				if (goalEntityHome.isPresent() == false) {
//			    					if (goal.size() > 0) {
//			    						goalsEntityHome.setGoal_time(Integer.parseInt(goal.get(0).text()));
//			    					}
//			    					goalsEntityHome.setHomeEntity(homeRepository.findByTeam(teamRepository2.findByName(homeTeam).get()).get()) ;
//			    					goalsEntityHome.setTeam(teamRepository2.findByName(homeTeam).get());
//			    					goalsEntityHome.setFixture(fixture2Repository.getOne(i));
//			    					goal2Repository.save(goalsEntityHome);
//			    				}
////			    		
//			    				GoalEntity2 goalsEntityAway = new GoalEntity2();
//			    				Optional<GoalEntity2> goalEntityAway = goal2Repository
//			    						.findByFixtureAndTeam(fixture2Repository.getOne(i), teamRepository2.findByName(awayTeam).get());
//			    				
//			    				if (goalEntityAway.isPresent() == false) {
//			    					if (goal.size() > 0) {
//			    						goalsEntityAway.setGoal_time(Integer.parseInt(goal.get(1).text()));
//			    					}
//			    					goalsEntityAway.setAwayEntity(awayRepository.findByTeam(teamRepository2.findByName(awayTeam).get()).get()) ;
//			    					goalsEntityAway.setTeam(teamRepository2.findByName(awayTeam).get());
//			    					goalsEntityAway.setFixture(fixture2Repository.getOne(i));
//			    					goal2Repository.save(goalsEntityAway);
//			    				}
//			    				
//			    				//fixture2Repository.save(fixtureEntity2);
//		    			    	 driver.quit();	
//		    			    	 
//		    			    }
				
 				if(driver.findElements(By.xpath("//ul[@class='stat']")).size() > 0)
 				{
 					WebElement mangThongKe1 = driver.findElement(By.xpath("//ul[@class='stat']"));
 	 				
 	 				List<WebElement> mangThongKe = mangThongKe1.findElements(By.tagName("li"));
 	 				List<WebElement> corner = driver.findElements(By.xpath("//span[@class='stat-c']"));
 	 				String a = mangThongKe.get(0).findElement(By.xpath("//span[@class='stat-title']")).getText(); 
 	 				
 	 		    	 String b = 	mangThongKe.get(0).findElement(By.xpath("//span[@class='stat-c']")).getText() ;
 					
 					
 					
 					Statistic2Entity statistic2EntityHome = new Statistic2Entity();

 					Optional<Statistic2Entity> statisticHome = statistic2EntityRepository.findByFixtureAndTeam(
 							fixture2Repository.getOne(i), teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get());
 					
 					if (statisticHome.isPresent() == false && corner.size() > 0) {
 						for (int j = 0; j < mangThongKe.size(); j++) {

 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Phạt góc")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Corner Kicks"))

 							{
 								statistic2EntityHome.setCornerKicks(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));
 							}

 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Phạt góc (HT)")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Corner Kicks(HT)")) {
 								statistic2EntityHome.setPhatGocHt(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Thẻ vàng")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Yellow Cards")) {
 								statistic2EntityHome.setTheVang(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Sút bóng")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Shots")) {
 								statistic2EntityHome.setSutBong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}

 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Sút cầu môn")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Shots on Goal")) {
 								statistic2EntityHome.setSutCauMon(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}

 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Tấn công")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Attacks")) {
 								statistic2EntityHome.setTanCong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("Tấn công nguy hiểm")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Dangerous Attacks")) {
 								statistic2EntityHome.setTancongNguyHiem(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}

// 	    					
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("Sút ngoài cầu môn")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Shots off Goal")) {
 								statistic2EntityHome.setSutNgoaiCauMon(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Cản bóng")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Blocked")) {
 								statistic2EntityHome.setCanBong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("Đá phạt trực tiếp")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Free Kicks")) {
 								statistic2EntityHome.setDaPhatTrucTiep(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText());

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("TL kiểm soát bóng")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Possession")) {
 								statistic2EntityHome.settLKiemSoatBong(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText());

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("TL kiểm soát bóng(HT)")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Possession(HT)")) {
 								statistic2EntityHome.settLKiemSoatBongHt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText());

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Chuyền bóng")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Passes")) {
 								statistic2EntityHome.setChuyenBong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("TL chuyền bóng thành công")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Successful Passes")) {
 								statistic2EntityHome.settLChuyenBongThanhCong(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText());

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Phạm lỗi")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Fouls")) {
 								statistic2EntityHome.setPhamLoi(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}

 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Việt vị")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Offsides")) {
 								statistic2EntityHome.setVietVi(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
// 	    					
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Đánh đầu")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Aerials")) {
 								statistic2EntityHome.setDanhDau(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}

 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("Đánh đầu thành công")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Aerials Won")) {
 								statistic2EntityHome.setDanhDauThanhCong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}

 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Cứu thua")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Saves")) {
 								statistic2EntityHome.setTacBong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
// 	    					
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Tắc bóng")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Tackles")) {
 								statistic2EntityHome.setTacBong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}

 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("Số lần thay người")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Substitutions")) {
 								statistic2EntityHome.setReBong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}

 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Rê bóng ")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Dribbles")) {
 								statistic2EntityHome.setReBong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
// 	    					
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Quả ném biên")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Throw-ins")) {
 								statistic2EntityHome.setQuaNemBien(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
// 	    					
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Phạt góc (OT)")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Corner Kicks(ET)")) {
 								statistic2EntityHome.setVietViOT(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Việt vị (OT)")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Offsides(ET)")) {
 								statistic2EntityHome.setVietVi(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("Thủ môn rời bỏ vị trí")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Yellow Cards(ET)")) {
 								statistic2EntityHome.setThuMonRoiViTri(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("Tắc bóng thành công")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Successful Tackles")) {
 								statistic2EntityHome.setTacBongThanhCong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Cắt bóng")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Interceptions")) {
 								statistic2EntityHome.setCatBong(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
// 	    					
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText().equals("Kiến tạo")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Assists")) {
 								statistic2EntityHome.setKienTao(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}
// 	    					
 							if (mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 									.equals("Thay người (OT)")
 									|| mangThongKe.get(j).findElement(By.className("stat-title")).getText()
 											.equals("Substitutions(ET)")) {
 								statistic2EntityHome.setThayNguoi(Integer.parseInt(
 										mangThongKe.get(j).findElements(By.className("stat-c")).get(0).getText()));

 							}

 						}

 						statistic2EntityHome.setTeam(teamRepository2.findByNameAndLogo(homeTeam, logoHomeNew).get());
 						statistic2EntityHome.setFixture(fixture2Repository.getOne(i));
 						statistic2EntityRepository.save(statistic2EntityHome);
 					}
 					Statistic2Entity statistic2EntityAway = new Statistic2Entity();

 					Optional<Statistic2Entity> statisticAway = statistic2EntityRepository.findByFixtureAndTeam(
 							fixture2Repository.getOne(i), teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get());
 					if (statisticAway.isPresent() == false && corner.isEmpty() == false) {
 						for (int k = 0; k < mangThongKe.size(); k++) {

 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Phạt góc")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Corner Kicks"))

 							{
 								statistic2EntityAway.setCornerKicks(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));
 							}

 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Phạt góc (HT)")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Corner Kicks(HT)")) {
 								statistic2EntityAway.setPhatGocHt(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Thẻ vàng")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Yellow Cards")) {
 								statistic2EntityAway.setTheVang(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Sút bóng")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Sút bóng")) {
 								statistic2EntityAway.setSutBong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}

 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Sút cầu môn")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Shots on Goal")) {
 								statistic2EntityAway.setSutCauMon(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}

 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Tấn công")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Attacks")) {
 								statistic2EntityAway.setTanCong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("Tấn công nguy hiểm")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Dangerous Attacks")) {
 								statistic2EntityAway.setTancongNguyHiem(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
// 		    				
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("Sút ngoài cầu môn")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Shots off Goal")) {
 								statistic2EntityAway.setSutNgoaiCauMon(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Cản bóng")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Blocked")) {
 								statistic2EntityAway.setCanBong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("Đá phạt trực tiếp")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Free Kicks")) {
 								statistic2EntityAway.setDaPhatTrucTiep(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText());

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("TL kiểm soát bóng")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Possession")) {
 								statistic2EntityAway.settLKiemSoatBong(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText());

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("TL kiểm soát bóng(HT)")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Possession(HT)")) {
 								statistic2EntityAway.settLKiemSoatBongHt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText());

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Chuyền bóng")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Passes")) {
 								statistic2EntityAway.setChuyenBong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("TL chuyền bóng thành công")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Successful Passes")) {
 								statistic2EntityAway.settLChuyenBongThanhCong(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText());

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Phạm lỗi")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Fouls")) {
 								statistic2EntityAway.setPhamLoi(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}

 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Việt vị")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Offsides")) {
 								statistic2EntityAway.setVietVi(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
// 		    				
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Đánh đầu")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Aerials")) {
 								statistic2EntityAway.setDanhDau(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}

 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("Đánh đầu thành công")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Aerials Won")) {
 								statistic2EntityAway.setDanhDauThanhCong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}

 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Cứu thua")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Saves")) {
 								statistic2EntityAway.setTacBong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
// 		    				
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Tắc bóng")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Tackles")) {
 								statistic2EntityAway.setTacBong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}

 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("Số lần thay người")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Substitutions")) {
 								statistic2EntityAway.setReBong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}

 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Rê bóng ")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Dribbles")) {
 								statistic2EntityAway.setReBong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
// 		    				
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Quả ném biên")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Throw-ins")) {
 								statistic2EntityAway.setQuaNemBien(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
// 		    				
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Phạt góc (OT)")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Corner Kicks(ET)")) {
 								statistic2EntityAway.setVietViOT(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Việt vị (OT)")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Offsides(ET)")) {
 								statistic2EntityAway.setVietVi(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("Thủ môn rời bỏ vị trí")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Yellow Cards(ET)")) {
 								statistic2EntityAway.setThuMonRoiViTri(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("Tắc bóng thành công")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Successful Tackles")) {
 								statistic2EntityAway.setTacBongThanhCong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Cắt bóng")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Interceptions")) {
 								statistic2EntityAway.setCatBong(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
// 		    				
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText().equals("Kiến tạo")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Assists")) {
 								statistic2EntityAway.setKienTao(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
// 		    				
 							if (mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 									.equals("Thay người (OT)")
 									|| mangThongKe.get(k).findElement(By.className("stat-title")).getText()
 											.equals("Substitutions(ET)")) {
 								statistic2EntityAway.setThayNguoi(Integer.parseInt(
 										mangThongKe.get(k).findElements(By.className("stat-c")).get(1).getText()));

 							}
 					
 				}
 				

				

						statistic2EntityAway.setTeam(teamRepository2.findByNameAndLogo(awayTeam, logoAwayNew).get());
						statistic2EntityAway.setFixture(fixture2Repository.getOne(i));
						statistic2EntityRepository.save(statistic2EntityAway);

					}
				}

				driver.quit();

			} else {
				System.out.println("so thu tu" + i);
			}

		} catch (IOException e1) {

			e1.printStackTrace();
		}

	}

	public boolean isElementPresent(By locatorKey, WebDriver driver) {
		try {
			Boolean isPresent = driver.findElements(locatorKey).size() > 0;

		} catch (NoSuchElementException e) {
			return false;
		}
		return true;
	}

	public  boolean doesElementExist(WebDriver driver, By byLocator) {
		try {
			driver.findElement(byLocator);
			return true; // Element found
		} catch (NoSuchElementException e) {
			return false; // Element not found
		}
	}

}
