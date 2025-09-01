package com.webhuong.project.converter;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.PlayerEntity;
import com.webhuong.project.entity.TeamEntity;
import com.webhuong.project.entity.TeamTransfer;
import com.webhuong.project.entity.TransferEntity;
import com.webhuong.project.model.Transfer;
import com.webhuong.project.model.Transfers;
import com.webhuong.project.repository.PlayerRepository;
import com.webhuong.project.repository.TeamRepository;
import com.webhuong.project.repository.TeamTransferRepository;
import com.webhuong.project.repository.TransferRepository;

@Repository
public class TransferConverter  {
	@Autowired
    private PlayerRepository playerRepository ;
	
	@Autowired
	private TransferRepository transferRepository ;
	@Autowired
	private TeamTransferRepository teamTransferRepository ;
	
	@Autowired
	private TeamRepository teamRepository ;
	public void toEntity (Transfers transfers){
		for (Transfer transfer  : transfers.getTransfers()) {
			ModelMapper mapper = new ModelMapper();
			
			TransferEntity transferEntity  = mapper.map(transfer, TransferEntity.class);
			
			if(transfers.getPlayer().getId()==null)
			{
				playerRepository.save(mapper.map(transfers.getPlayer(),PlayerEntity.class));
				transferEntity.setPlayer(playerRepository.findById(transfers.getPlayer().getId()).get());
			}else
			{
				transferEntity.setPlayer(playerRepository.findById(transfers.getPlayer().getId()).get());
			}
			
			transferEntity.setUpdate1(transfers.getUpdate());

			
			TeamTransfer teamTransfer = mapper.map(transfer.getTeams().getIn(),TeamTransfer.class);
			teamTransferRepository.save(teamTransfer);
		    transferEntity.getTeamtransfers().add(teamTransferRepository.findById(transfer.getTeams().getIn().getId()).get());
			
		    TeamTransfer teamTransfer1 = mapper.map(transfer.getTeams().getOut(),TeamTransfer.class);
			teamTransferRepository.save(teamTransfer1);
		    transferEntity.getTeamtransfers().add(teamTransferRepository.findById(transfer.getTeams().getOut().getId()).get());
		   if(transferRepository.findByPlayerAndTypeAndDate(mapper.map(transfers.getPlayer(),PlayerEntity.class), transferEntity.getType(), transferEntity.getDate()).isPresent()==false)
		   {
			   transferRepository.save(transferEntity);
		   }
			  
			
		}
	
		
	}
	
	
	
}
