package org.ds.sta.portfolio.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.ds.sta.portfolio.model.ApplicationInfo;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PortfolioController {
    
	@GetMapping(value="/{version}/info", version="1.0.0")
    public EntityModel<ApplicationInfo> info(@PathVariable("version") String version) {
        EntityModel<ApplicationInfo> entityModel = EntityModel.of(new ApplicationInfo("portfolio-service", "1.0.0"));
    	WebMvcLinkBuilder linkBuilder = linkTo(methodOn(this.getClass()).info(version));
    	entityModel.add(linkBuilder.withSelfRel());
        return entityModel;
    }
}
