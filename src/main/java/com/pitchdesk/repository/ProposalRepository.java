package com.pitchdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pitchdesk.entity.Proposal;

public interface ProposalRepository extends JpaRepository<Proposal, Long> {

}
