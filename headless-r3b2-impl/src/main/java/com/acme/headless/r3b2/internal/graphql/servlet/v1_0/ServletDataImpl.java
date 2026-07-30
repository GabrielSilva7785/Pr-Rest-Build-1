/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.acme.headless.r3b2.internal.graphql.servlet.v1_0;

import com.acme.headless.r3b2.internal.graphql.mutation.v1_0.Mutation;
import com.acme.headless.r3b2.internal.graphql.query.v1_0.Query;
import com.acme.headless.r3b2.internal.resource.v1_0.FooResourceImpl;
import com.acme.headless.r3b2.internal.resource.v1_0.GooResourceImpl;
import com.acme.headless.r3b2.resource.v1_0.FooResource;
import com.acme.headless.r3b2.resource.v1_0.GooResource;

import com.liferay.portal.kernel.util.ObjectValuePair;
import com.liferay.portal.vulcan.graphql.servlet.ServletData;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Generated;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.ComponentServiceObjects;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.annotations.ReferenceScope;

/**
 * @author Jonah the son of Amittai
 * @generated
 */
@Component(service = ServletData.class)
@Generated("")
public class ServletDataImpl implements ServletData {

	@Activate
	public void activate(BundleContext bundleContext) {
		Mutation.setFooResourceComponentServiceObjects(
			_fooResourceComponentServiceObjects);
		Mutation.setGooResourceComponentServiceObjects(
			_gooResourceComponentServiceObjects);

		Query.setFooResourceComponentServiceObjects(
			_fooResourceComponentServiceObjects);
		Query.setGooResourceComponentServiceObjects(
			_gooResourceComponentServiceObjects);
	}

	public String getApplicationName() {
		return "Acme.Headless.R3B2";
	}

	@Override
	public Mutation getMutation() {
		return new Mutation();
	}

	@Override
	public String getPath() {
		return "/headless-r3b2-graphql/v1_0";
	}

	@Override
	public Query getQuery() {
		return new Query();
	}

	public ObjectValuePair<Class<?>, String> getResourceMethodObjectValuePair(
		String methodName, boolean mutation) {

		if (mutation) {
			return _resourceMethodObjectValuePairs.get(
				"mutation#" + methodName);
		}

		return _resourceMethodObjectValuePairs.get("query#" + methodName);
	}

	private static final Map<String, ObjectValuePair<Class<?>, String>>
		_resourceMethodObjectValuePairs =
			new HashMap<String, ObjectValuePair<Class<?>, String>>() {
				{
					put(
						"mutation#deleteFoo",
						new ObjectValuePair<>(
							FooResourceImpl.class, "deleteFoo"));
					put(
						"mutation#deleteFooBatch",
						new ObjectValuePair<>(
							FooResourceImpl.class, "deleteFooBatch"));
					put(
						"mutation#patchFoo",
						new ObjectValuePair<>(
							FooResourceImpl.class, "patchFoo"));
					put(
						"mutation#createFoo",
						new ObjectValuePair<>(
							FooResourceImpl.class, "postFoo"));
					put(
						"mutation#createFooBatch",
						new ObjectValuePair<>(
							FooResourceImpl.class, "postFooBatch"));
					put(
						"mutation#updateFoo",
						new ObjectValuePair<>(FooResourceImpl.class, "putFoo"));
					put(
						"mutation#updateFooBatch",
						new ObjectValuePair<>(
							FooResourceImpl.class, "putFooBatch"));
					put(
						"mutation#deleteGoo",
						new ObjectValuePair<>(
							GooResourceImpl.class, "deleteGoo"));
					put(
						"mutation#deleteGooBatch",
						new ObjectValuePair<>(
							GooResourceImpl.class, "deleteGooBatch"));
					put(
						"mutation#patchGoo",
						new ObjectValuePair<>(
							GooResourceImpl.class, "patchGoo"));
					put(
						"mutation#createFooGoo",
						new ObjectValuePair<>(
							GooResourceImpl.class, "postFooGoo"));
					put(
						"mutation#createFooGooBatch",
						new ObjectValuePair<>(
							GooResourceImpl.class, "postFooGooBatch"));
					put(
						"mutation#createFooGoosPageExportBatch",
						new ObjectValuePair<>(
							GooResourceImpl.class,
							"postFooGoosPageExportBatch"));
					put(
						"mutation#updateGoo",
						new ObjectValuePair<>(GooResourceImpl.class, "putGoo"));
					put(
						"mutation#updateGooBatch",
						new ObjectValuePair<>(
							GooResourceImpl.class, "putGooBatch"));

					put(
						"query#foo",
						new ObjectValuePair<>(FooResourceImpl.class, "getFoo"));
					put(
						"query#foo",
						new ObjectValuePair<>(
							FooResourceImpl.class, "getFooPage"));
					put(
						"query#fooGoos",
						new ObjectValuePair<>(
							GooResourceImpl.class, "getFooGoosPage"));
					put(
						"query#goo",
						new ObjectValuePair<>(GooResourceImpl.class, "getGoo"));

					put(
						"query#Goo.foo",
						new ObjectValuePair<>(FooResourceImpl.class, "getFoo"));
					put(
						"query#Foo.goos",
						new ObjectValuePair<>(
							GooResourceImpl.class, "getFooGoosPage"));
				}
			};

	@Reference(scope = ReferenceScope.PROTOTYPE_REQUIRED)
	private ComponentServiceObjects<FooResource>
		_fooResourceComponentServiceObjects;

	@Reference(scope = ReferenceScope.PROTOTYPE_REQUIRED)
	private ComponentServiceObjects<GooResource>
		_gooResourceComponentServiceObjects;

}
// LIFERAY-REST-BUILDER-HASH:1550413770