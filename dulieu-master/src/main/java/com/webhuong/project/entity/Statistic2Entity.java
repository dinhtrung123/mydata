package com.webhuong.project.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;



@Entity
@Table(name = "statistic2")
public class Statistic2Entity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "ShotsOnGoal")
	private Integer shotsOnGoal;
    
	@Column(name = "shotsOffGoal")
	private Integer shotsOffGoal;

	@Column(name = "totalShots")
	private Integer totalShots;

	@Column(name = "blockedShots")
	private Integer blockedShots;

	@Column(name = "shotsInsidebox")
	private Integer shotsInsidebox;

	@Column(name = "shotsOutsidebox")
	private Integer shotsOutsidebox;

	@Column(name = "fouls")
	private Integer fouls;

	@Column(name = "cornerKicks")
	private Integer cornerKicks;

	@Column(name = "offsides")
	private Integer offsides;

	@Column(name = "ballPossession")
	private String ballPossession;

	@Column(name = "yellowCards")
	private Integer yellowCards;

	@Column(name = "redCards")
	private Integer redCards;

	@Column(name = "goalkeeperSaves")
	private Integer goalkeeperSaves;

	@Column(name = "totalPasses")
	private Integer totalPasses;

	@Column(name = "passesAccurate")
	private Integer passesAccurate;

	@Column(name = "passes")
	private String passes;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "team_id")
	private TeamEntity2 team;

	@ManyToOne
	@JoinColumn(name = "fixture_id")
	private FixtureEntity2 fixture;
	
	@Column(name = "phatGoc")
	private Integer phatGoc;
	
	@Column(name = "phatGocHt")
	private Integer phatGocHt;
	
	
	@Column(name = "theVang")
	private Integer theVang;
	
	
	@Column(name = "sutBong")
	private Integer sutBong;
	
	
	@Column(name = "sutCauMon")
	private Integer sutCauMon;
	
	
	@Column(name = "tanCong")
	private Integer tanCong;
	
	
	@Column(name = "tancongNguyHiem")
	private Integer tancongNguyHiem;
	
	
	@Column(name = "sutNgoaiCauMon")
	private Integer sutNgoaiCauMon;
	
	
	@Column(name = "canBong")
	private Integer canBong;
	
	
	@Column(name = "daPhatTrucTiep")
	private String daPhatTrucTiep;
	
	
	@Column(name = "tLKiemSoatBong")
	private String tLKiemSoatBong;
	
	@Column(name = "tLKiemSoatBongHt")
	private String tLKiemSoatBongHt;
	
	@Column(name = "chuyenBong")
	private Integer chuyenBong;
	
	@Column(name = "tLChuyenBongThanhCong")
	private String tLChuyenBongThanhCong;
	
	@Column(name = "phamLoi")
	private Integer phamLoi;
	
	@Column(name = "vietVi")
	private Integer vietVi;
	
	@Column(name = "danhDau")
	private Integer danhDau;
	
	@Column(name = "danhDauThanhCong")
	private Integer danhDauThanhCong;
	
	@Column(name = "cuuThua")
	private Integer cuuThua;
	
	@Column(name = "tacBong")
	private Integer tacBong;
	@Column(name = "soLanThayNguoi")
	private Integer soLanThayNguoi;
	
	@Column(name = "reBong")
	private Integer reBong;
	
	@Column(name = "phatGocOT")
	private Integer phatGocOT;
	
	@Column(name = "vietViOT")
	private Integer vietViOT;
	
	@Column(name = "thuMonRoiViTri")
	private Integer thuMonRoiViTri;
	
	@Column(name = "tacBongThanhCong")
	private Integer tacBongThanhCong;
	
	@Column(name = "catBong")
	private Integer catBong;
	
	@Column(name = "kienTao")
	private Integer kienTao;
	
	@Column(name = "thayNguoi")
	private Integer thayNguoi;
	
	@Column(name = "cuPhatBong")
	private Integer cuPhatBong;
	
	@Column(name = "theVangDauTien")
	private Integer theVangDauTien;
	
	@Column(name = "theVangCuoiCung")
	private String theVangCuoiCung;
	
	@Column(name = "thayNguoiDauTien")
	private String thayNguoiDauTien;
	
	@Column(name = "thayNguoiCuoiCung")
	private String thayNguoiCuoiCung;
	
	@Column(name = "phatGocDauTien")
	private String phatGocDauTien;
	
	@Column(name = "phatGoccuoiCung")
	private String phatGoccuoiCung;
	
	@Column(name = "vietViDauTien")
	private String vietViDauTien;
	
	@Column(name = "vietViCuoiCung")
	private String vietViCuoiCung;
	
	@Column(name = "quaNemBien")
	private Integer quaNemBien;
	
//	@OneToMany( mappedBy = "statistic2Entity", cascade = CascadeType.ALL)
//	private List<HomeEntity> homeEntities = new ArrayList<>();

	
//	@OneToMany( mappedBy = "statistic2Entity", cascade = CascadeType.ALL)
//	private List<AwayEntity> awayEntities = new ArrayList<>();
	
	
	

//	public List<AwayEntity> getAwayEntities() {
//		return awayEntities;
//	}
//
//	public void setAwayEntities(List<AwayEntity> awayEntities) {
//		this.awayEntities = awayEntities;
//	}

//	public List<HomeEntity> getHomeEntities() {
//		return homeEntities;
//	}
//
//	public void setHomeEntities(List<HomeEntity> homeEntities) {
//		this.homeEntities = homeEntities;
//	}

	public Integer getChuyenBong() {
		return chuyenBong;
	}

	public void setChuyenBong(Integer chuyenBong) {
		this.chuyenBong = chuyenBong;
	}

	public String getPhatGocDauTien() {
		return phatGocDauTien;
	}

	public void setPhatGocDauTien(String phatGocDauTien) {
		this.phatGocDauTien = phatGocDauTien;
	}

	public String getPhatGoccuoiCung() {
		return phatGoccuoiCung;
	}

	public void setPhatGoccuoiCung(String phatGoccuoiCung) {
		this.phatGoccuoiCung = phatGoccuoiCung;
	}

	public String getVietViDauTien() {
		return vietViDauTien;
	}

	public void setVietViDauTien(String vietViDauTien) {
		this.vietViDauTien = vietViDauTien;
	}

	public String getVietViCuoiCung() {
		return vietViCuoiCung;
	}

	public void setVietViCuoiCung(String vietViCuoiCung) {
		this.vietViCuoiCung = vietViCuoiCung;
	}

	public Integer getQuaNemBien() {
		return quaNemBien;
	}

	public void setQuaNemBien(Integer quaNemBien) {
		this.quaNemBien = quaNemBien;
	}

	public Integer getPhatGoc() {
		return phatGoc;
	}

	public void setPhatGoc(Integer phatGoc) {
		this.phatGoc = phatGoc;
	}

	public Integer getPhatGocHt() {
		return phatGocHt;
	}

	public void setPhatGocHt(Integer phatGocHt) {
		this.phatGocHt = phatGocHt;
	}

	public Integer getTheVang() {
		return theVang;
	}

	public void setTheVang(Integer theVang) {
		this.theVang = theVang;
	}

	public Integer getSutBong() {
		return sutBong;
	}

	public void setSutBong(Integer sutBong) {
		this.sutBong = sutBong;
	}

	public Integer getSutCauMon() {
		return sutCauMon;
	}

	public void setSutCauMon(Integer sutCauMon) {
		this.sutCauMon = sutCauMon;
	}

	public Integer getTanCong() {
		return tanCong;
	}

	public void setTanCong(Integer tanCong) {
		this.tanCong = tanCong;
	}

	public Integer getTancongNguyHiem() {
		return tancongNguyHiem;
	}

	public void setTancongNguyHiem(Integer tancongNguyHiem) {
		this.tancongNguyHiem = tancongNguyHiem;
	}

	public Integer getSutNgoaiCauMon() {
		return sutNgoaiCauMon;
	}

	public void setSutNgoaiCauMon(Integer sutNgoaiCauMon) {
		this.sutNgoaiCauMon = sutNgoaiCauMon;
	}

	

	

	public Integer getCanBong() {
		return canBong;
	}

	public void setCanBong(Integer canBong) {
		this.canBong = canBong;
	}

	public String getDaPhatTrucTiep() {
		return daPhatTrucTiep;
	}

	public void setDaPhatTrucTiep(String daPhatTrucTiep) {
		this.daPhatTrucTiep = daPhatTrucTiep;
	}


	public String gettLKiemSoatBong() {
		return tLKiemSoatBong;
	}

	public void settLKiemSoatBong(String tLKiemSoatBong) {
		this.tLKiemSoatBong = tLKiemSoatBong;
	}

	
	public String gettLKiemSoatBongHt() {
		return tLKiemSoatBongHt;
	}

	public void settLKiemSoatBongHt(String tLKiemSoatBongHt) {
		this.tLKiemSoatBongHt = tLKiemSoatBongHt;
	}

	public String gettLChuyenBongThanhCong() {
		return tLChuyenBongThanhCong;
	}

	public void settLChuyenBongThanhCong(String tLChuyenBongThanhCong) {
		this.tLChuyenBongThanhCong = tLChuyenBongThanhCong;
	}

	public Integer getPhamLoi() {
		return phamLoi;
	}

	public void setPhamLoi(Integer phamLoi) {
		this.phamLoi = phamLoi;
	}



	public Integer getVietVi() {
		return vietVi;
	}

	public void setVietVi(Integer vietVi) {
		this.vietVi = vietVi;
	}

	public Integer getDanhDau() {
		return danhDau;
	}

	public void setDanhDau(Integer danhDau) {
		this.danhDau = danhDau;
	}

	public Integer getDanhDauThanhCong() {
		return danhDauThanhCong;
	}

	public void setDanhDauThanhCong(Integer danhDauThanhCong) {
		this.danhDauThanhCong = danhDauThanhCong;
	}

	public Integer getCuuThua() {
		return cuuThua;
	}

	public void setCuuThua(Integer cuuThua) {
		this.cuuThua = cuuThua;
	}

	public Integer getTacBong() {
		return tacBong;
	}

	public void setTacBong(Integer tacBong) {
		this.tacBong = tacBong;
	}

	public Integer getSoLanThayNguoi() {
		return soLanThayNguoi;
	}

	public void setSoLanThayNguoi(Integer soLanThayNguoi) {
		this.soLanThayNguoi = soLanThayNguoi;
	}

	public Integer getReBong() {
		return reBong;
	}

	public void setReBong(Integer reBong) {
		this.reBong = reBong;
	}

	public Integer getPhatGocOT() {
		return phatGocOT;
	}

	public void setPhatGocOT(Integer phatGocOT) {
		this.phatGocOT = phatGocOT;
	}

	public Integer getVietViOT() {
		return vietViOT;
	}

	public void setVietViOT(Integer vietViOT) {
		this.vietViOT = vietViOT;
	}

	public Integer getThuMonRoiViTri() {
		return thuMonRoiViTri;
	}

	public void setThuMonRoiViTri(Integer thuMonRoiViTri) {
		this.thuMonRoiViTri = thuMonRoiViTri;
	}

	public Integer getTacBongThanhCong() {
		return tacBongThanhCong;
	}

	public void setTacBongThanhCong(Integer tacBongThanhCong) {
		this.tacBongThanhCong = tacBongThanhCong;
	}

	public Integer getCatBong() {
		return catBong;
	}

	public void setCatBong(Integer catBong) {
		this.catBong = catBong;
	}

	public Integer getKienTao() {
		return kienTao;
	}

	public void setKienTao(Integer kienTao) {
		this.kienTao = kienTao;
	}

	public Integer getThayNguoi() {
		return thayNguoi;
	}

	public void setThayNguoi(Integer thayNguoi) {
		this.thayNguoi = thayNguoi;
	}

	public Integer getCuPhatBong() {
		return cuPhatBong;
	}

	public void setCuPhatBong(Integer cuPhatBong) {
		this.cuPhatBong = cuPhatBong;
	}

	public Integer getTheVangDauTien() {
		return theVangDauTien;
	}

	public void setTheVangDauTien(Integer theVangDauTien) {
		this.theVangDauTien = theVangDauTien;
	}


	public String getTheVangCuoiCung() {
		return theVangCuoiCung;
	}

	public void setTheVangCuoiCung(String theVangCuoiCung) {
		this.theVangCuoiCung = theVangCuoiCung;
	}


	public String getThayNguoiDauTien() {
		return thayNguoiDauTien;
	}

	public void setThayNguoiDauTien(String thayNguoiDauTien) {
		this.thayNguoiDauTien = thayNguoiDauTien;
	}

	
	public String getThayNguoiCuoiCung() {
		return thayNguoiCuoiCung;
	}

	public void setThayNguoiCuoiCung(String thayNguoiCuoiCung) {
		this.thayNguoiCuoiCung = thayNguoiCuoiCung;
	}

	
	

	

	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getShotsOnGoal() {
		return shotsOnGoal;
	}

	public void setShotsOnGoal(Integer shotsOnGoal) {
		this.shotsOnGoal = shotsOnGoal;
	}

	public Integer getShotsOffGoal() {
		return shotsOffGoal;
	}

	public void setShotsOffGoal(Integer shotsOffGoal) {
		this.shotsOffGoal = shotsOffGoal;
	}

	public Integer getTotalShots() {
		return totalShots;
	}

	public void setTotalShots(Integer totalShots) {
		this.totalShots = totalShots;
	}

	public Integer getBlockedShots() {
		return blockedShots;
	}

	public void setBlockedShots(Integer blockedShots) {
		this.blockedShots = blockedShots;
	}

	public Integer getShotsInsidebox() {
		return shotsInsidebox;
	}

	public void setShotsInsidebox(Integer shotsInsidebox) {
		this.shotsInsidebox = shotsInsidebox;
	}

	public Integer getShotsOutsidebox() {
		return shotsOutsidebox;
	}

	public void setShotsOutsidebox(Integer shotsOutsidebox) {
		this.shotsOutsidebox = shotsOutsidebox;
	}

	public Integer getFouls() {
		return fouls;
	}

	public void setFouls(Integer fouls) {
		this.fouls = fouls;
	}

	public Integer getCornerKicks() {
		return cornerKicks;
	}

	public void setCornerKicks(Integer cornerKicks) {
		this.cornerKicks = cornerKicks;
	}

	public Integer getOffsides() {
		return offsides;
	}

	public void setOffsides(Integer offsides) {
		this.offsides = offsides;
	}

	public String getBallPossession() {
		return ballPossession;
	}

	public void setBallPossession(String ballPossession) {
		this.ballPossession = ballPossession;
	}

	public Integer getYellowCards() {
		return yellowCards;
	}

	public void setYellowCards(Integer yellowCards) {
		this.yellowCards = yellowCards;
	}

	public Integer getRedCards() {
		return redCards;
	}

	public void setRedCards(Integer redCards) {
		this.redCards = redCards;
	}

	public Integer getGoalkeeperSaves() {
		return goalkeeperSaves;
	}

	public void setGoalkeeperSaves(Integer goalkeeperSaves) {
		this.goalkeeperSaves = goalkeeperSaves;
	}

	public Integer getTotalPasses() {
		return totalPasses;
	}

	public void setTotalPasses(Integer totalPasses) {
		this.totalPasses = totalPasses;
	}

	public Integer getPassesAccurate() {
		return passesAccurate;
	}

	public void setPassesAccurate(Integer passesAccurate) {
		this.passesAccurate = passesAccurate;
	}

	public String getPasses() {
		return passes;
	}

	public void setPasses(String passes) {
		this.passes = passes;
	}

	public TeamEntity2 getTeam() {
		return team;
	}

	public void setTeam(TeamEntity2 team) {
		this.team = team;
	}

	public FixtureEntity2 getFixture() {
		return fixture;
	}

	public void setFixture(FixtureEntity2 fixture) {
		this.fixture = fixture;
	}
	
	
	
	
}
