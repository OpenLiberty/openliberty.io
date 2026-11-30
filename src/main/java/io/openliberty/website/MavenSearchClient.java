/*******************************************************************************
 * Copyright (c) 2026 IBM Corporation and others.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *     IBM Corporation - initial API and implementation
 *******************************************************************************/
package io.openliberty.website;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(baseUri = Constants.SONATYPE_SEARCH_URL)
@Path("solrsearch")
public interface MavenSearchClient {

    @GET
    @Path("select")
    @Produces(MediaType.APPLICATION_JSON)
    public String search(@QueryParam("q") String query,
                         @QueryParam("core") String core,
                         @QueryParam("rows") int rows,
                         @QueryParam("wt") String wt,
                         @QueryParam("sort") String sort);

}
