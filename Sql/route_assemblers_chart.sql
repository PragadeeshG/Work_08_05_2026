create table if not exists route_assemblers_chart(
router_component_definition Integer not null,
route_assemblers_id Integer null,
route_assemblers_budget_indicator varchar(255) null,
route_assemblers_sheet varchar(255) null,
route_assemblers_control_flag varchar(255) null,
route_assemblers_desc varchar(255) null,
route_assemblers_short_desc varchar(255) null,
route_assemblers_type varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint route_assemblers_chart_pk primary key(router_component_definition));