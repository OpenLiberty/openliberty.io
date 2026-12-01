/*******************************************************************************
 * Copyright (c) 2017 IBM Corporation and others.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *     IBM Corporation - initial API and implementation
 *******************************************************************************/
package io.openliberty.website;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import org.eclipse.microprofile.rest.client.inject.RestClient;

/**
 * The GitHub manager fetches issues from GitHub and passes it back to the Open Liberty website
 * rest API. 
 */
@ApplicationScoped
public class GitHubManager {

    private GitHubClient client;

    // Required by CDI for the normal-scoped bean proxy.
    public GitHubManager() {
    }

    @Inject
    public GitHubManager(@RestClient GitHubClient client) {
        this.client = client;
    }

    public String getIssues() {
        return client.getIssues("Basic " + System.getenv(Constants.PAT_ENV_VARIABLE_NAME), "update");
    }

}
