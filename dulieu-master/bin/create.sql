create table assist (id bigint not null, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, name varchar(255), extra varchar(255), primary key (id)) engine=MyISAM
create table bet (id bigint not null, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, name varchar(255), bookmakers_id bigint, primary key (id)) engine=MyISAM
create table birth (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, country varchar(255), date varchar(255), place varchar(255), primary key (id)) engine=MyISAM
create table bookmakers (id bigint not null, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, name varchar(255), fixture_id bigint, primary key (id)) engine=MyISAM
create table country (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, code varchar(255), flag varchar(255), name varchar(255), primary key (id)) engine=MyISAM
create table event (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, comments varchar(255), detail varchar(255), type varchar(255), assis_id bigint, fixture_id bigint, player_id bigint, time_id bigint, primary key (id)) engine=MyISAM
create table extratime (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, away integer, home integer, primary key (id)) engine=MyISAM
create table fixture (id bigint not null, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, referee varchar(255), timestamp bigint, timezone varchar(255), extratime_id bigint, fulltime_id bigint, goal_id bigint, halftime_id bigint, league_id bigint, penalty_id bigint, periods_id bigint, status_id bigint, primary key (id)) engine=MyISAM
create table fixture_team (fixtureid bigint not null, teamid bigint not null) engine=MyISAM
create table fulltime (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, away integer, home integer, primary key (id)) engine=MyISAM
create table goal (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, away integer, home integer, primary key (id)) engine=MyISAM
create table halftime (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, away integer, home integer, primary key (id)) engine=MyISAM
create table league (id bigint not null, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, logo varchar(255), name varchar(255), round varchar(255), type varchar(255), country_id bigint, primary key (id)) engine=MyISAM
create table league_season (leagueid bigint not null, seasonid bigint not null) engine=MyISAM
create table league_team (id bigint not null auto_increment, league_id bigint, team_id bigint, primary key (id)) engine=MyISAM
create table penalty (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, away integer, home integer, primary key (id)) engine=MyISAM
create table periods (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, first bigint, second bigint, primary key (id)) engine=MyISAM
create table player (id bigint not null, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, age integer, firstname varchar(255), height varchar(255), injured varchar(255), lastname varchar(255), name varchar(255), nationality varchar(255), photo varchar(255), birth_id bigint, primary key (id)) engine=MyISAM
create table player_team (id bigint not null auto_increment, player_id bigint, team_id bigint, primary key (id)) engine=MyISAM
create table season (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, current bit, end varchar(255), start varchar(255), year integer, primary key (id)) engine=MyISAM
create table statistic (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, type varchar(255), value varchar(255), team_id bigint, primary key (id)) engine=MyISAM
create table status (id bigint not null auto_increment, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, chieudai varchar(255), chieurong varchar(255), elapsed integer, primary key (id)) engine=MyISAM
create table team (id bigint not null, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, country varchar(255), founded integer, logo varchar(255), name varchar(255), national bit, primary key (id)) engine=MyISAM
create table team_season (id bigint not null auto_increment, season_id bigint, team_id bigint, primary key (id)) engine=MyISAM
create table time (id bigint not null auto_increment, createdby varchar(255), createddate datetime, elapsed integer, extra varchar(255), modifiedby varchar(255), modifieddate datetime, primary key (id)) engine=MyISAM
create table value (id bigint not null, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, odd varchar(255), value varchar(255), bet_id bigint, primary key (id)) engine=MyISAM
create table venue (id bigint not null, createdby varchar(255), createddate datetime, modifiedby varchar(255), modifieddate datetime, city varchar(255), name varchar(255), team_id bigint, primary key (id)) engine=MyISAM
alter table bet add constraint FKlamyf4lnmqh2c7fe0mbf66yk foreign key (bookmakers_id) references bookmakers (id)
alter table bet add constraint FKk8ufv339uilh7j8jhgslof40l foreign key (id) references bet (id)
alter table bookmakers add constraint FKmu0gwukvimix0r1hu2xkad62h foreign key (fixture_id) references fixture (id)
alter table bookmakers add constraint FKl9nd74r3rxpr75sevgkw7i8go foreign key (id) references bookmakers (id)
alter table event add constraint FK9safmfqqk4pn6a986qbl78fal foreign key (assis_id) references assist (id)
alter table event add constraint FKpeqe1hv1s9ep0lh3soq6lc41u foreign key (fixture_id) references fixture (id)
alter table event add constraint FKacbsfyuturyd55axsi1p9t5ly foreign key (player_id) references player (id)
alter table event add constraint FKmb2jk8rlg3qg0snjqgxiwm7pj foreign key (time_id) references time (id)
alter table event add constraint FK8suau2odh7wk8gwgicaa2i7rv foreign key (id) references event (id)
alter table fixture add constraint FKfovfexjx2ggxi11wcju3l7bqy foreign key (extratime_id) references extratime (id)
alter table fixture add constraint FKh6aqwe8kfldwws0uu42pw4d98 foreign key (fulltime_id) references fulltime (id)
alter table fixture add constraint FKeowabqq303sw2hmneyluqbgij foreign key (goal_id) references goal (id)
alter table fixture add constraint FKa0bwoa45af4hisrlffstf9jib foreign key (halftime_id) references halftime (id)
alter table fixture add constraint FKsb7aaclwcxtb0cw264o49ut7c foreign key (league_id) references league (id)
alter table fixture add constraint FKcxvalohshqvaijqi7fytpi0yj foreign key (penalty_id) references penalty (id)
alter table fixture add constraint FK2kgsxo4cw8a73seyn6kqw7ptf foreign key (periods_id) references periods (id)
alter table fixture add constraint FK2jtdsypoffcpc7csdldgxo0a8 foreign key (status_id) references status (id)
alter table fixture_team add constraint FK7e26fxt62k3yxm7gkj56rh1b1 foreign key (teamid) references team (id)
alter table fixture_team add constraint FK1ow8kid9jukfqmkddhdxd0l5s foreign key (fixtureid) references fixture (id)
alter table league add constraint FKtdt2rqg50rlqti7yubvppq25e foreign key (country_id) references country (id)
alter table league_season add constraint FKkt64wc08v033y0wfkjcw6xp9n foreign key (seasonid) references season (id)
alter table league_season add constraint FKa7dhj7nc9670c5s4bk5w3cy0j foreign key (leagueid) references league (id)
alter table league_team add constraint FK7lw4tuad0laxyu4bm5bwov9t1 foreign key (league_id) references league (id)
alter table league_team add constraint FKrd24h3bourg4odyux7n0p2e2w foreign key (team_id) references team (id)
alter table player add constraint FKf5wdhtxr2sm64d4ksogeis91u foreign key (birth_id) references birth (id)
alter table player_team add constraint FKi5rpfhkcbhcotndp7k623f4y0 foreign key (player_id) references player (id)
alter table player_team add constraint FK9axcbkwl4aiy4b9stqe31q2k foreign key (team_id) references team (id)
alter table statistic add constraint FKep3aq0gpb8hs3y5x47ebhgvxv foreign key (team_id) references team (id)
alter table team_season add constraint FKmdk1bp6p9phmdrmetg0llc7oq foreign key (season_id) references season (id)
alter table team_season add constraint FK2bk52607snt5wvew81si9193q foreign key (team_id) references team (id)
alter table team_season add constraint FKj6xnnvknuui04jmmtcg88pvm6 foreign key (id) references team_season (id)
alter table value add constraint FKmntg2n9hdbtqrkyby2qioukvr foreign key (bet_id) references bet (id)
alter table value add constraint FKnvdbgg4lrejewq4chh96cfpsf foreign key (id) references value (id)
alter table venue add constraint FKr77d8w5lu67piir16cf52at9k foreign key (team_id) references team (id)
