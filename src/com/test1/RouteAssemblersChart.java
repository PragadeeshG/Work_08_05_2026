package com.test1;

public class RouteAssemblersChart {
	private Integer routerComponentDefinition;
	private Integer routeAssemblersId;
	private String routeAssemblersBudgetIndicator;
	private String routeAssemblersSheet;
	private String routeAssemblersControlFlag;
	private String routeAssemblersDesc;
	private String routeAssemblersShortDesc;
	private String routeAssemblersType;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public RouteAssemblersChart() {

	}

	public RouteAssemblersChart(Integer routerComponentDefinition, Integer routeAssemblersId,
			String routeAssemblersBudgetIndicator, String routeAssemblersSheet, String routeAssemblersControlFlag,
			String routeAssemblersDesc, String routeAssemblersShortDesc, String routeAssemblersType,
			String creationDate, String modifiedDate, String entityState) {
		super();
		this.routerComponentDefinition = routerComponentDefinition;
		this.routeAssemblersId = routeAssemblersId;
		this.routeAssemblersBudgetIndicator = routeAssemblersBudgetIndicator;
		this.routeAssemblersSheet = routeAssemblersSheet;
		this.routeAssemblersControlFlag = routeAssemblersControlFlag;
		this.routeAssemblersDesc = routeAssemblersDesc;
		this.routeAssemblersShortDesc = routeAssemblersShortDesc;
		this.routeAssemblersType = routeAssemblersType;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public Integer getRouterComponentDefinition() {
		return routerComponentDefinition;
	}

	public void setRouterComponentDefinition(Integer routerComponentDefinition) {
		this.routerComponentDefinition = routerComponentDefinition;
	}

	public Integer getRouteAssemblersId() {
		return routeAssemblersId;
	}

	public void setRouteAssemblersId(Integer routeAssemblersId) {
		this.routeAssemblersId = routeAssemblersId;
	}

	public String getRouteAssemblersBudgetIndicator() {
		return routeAssemblersBudgetIndicator;
	}

	public void setRouteAssemblersBudgetIndicator(String routeAssemblersBudgetIndicator) {
		this.routeAssemblersBudgetIndicator = routeAssemblersBudgetIndicator;
	}

	public String getRouteAssemblersSheet() {
		return routeAssemblersSheet;
	}

	public void setRouteAssemblersSheet(String routeAssemblersSheet) {
		this.routeAssemblersSheet = routeAssemblersSheet;
	}

	public String getRouteAssemblersControlFlag() {
		return routeAssemblersControlFlag;
	}

	public void setRouteAssemblersControlFlag(String routeAssemblersControlFlag) {
		this.routeAssemblersControlFlag = routeAssemblersControlFlag;
	}

	public String getRouteAssemblersDesc() {
		return routeAssemblersDesc;
	}

	public void setRouteAssemblersDesc(String routeAssemblersDesc) {
		this.routeAssemblersDesc = routeAssemblersDesc;
	}

	public String getRouteAssemblersShortDesc() {
		return routeAssemblersShortDesc;
	}

	public void setRouteAssemblersShortDesc(String routeAssemblersShortDesc) {
		this.routeAssemblersShortDesc = routeAssemblersShortDesc;
	}

	public String getRouteAssemblersType() {
		return routeAssemblersType;
	}

	public void setRouteAssemblersType(String routeAssemblersType) {
		this.routeAssemblersType = routeAssemblersType;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
