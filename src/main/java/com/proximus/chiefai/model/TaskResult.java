package com.proximus.chiefai.model;

import java.util.List;

public record TaskResult(String intent, List<Task> tasks) {}