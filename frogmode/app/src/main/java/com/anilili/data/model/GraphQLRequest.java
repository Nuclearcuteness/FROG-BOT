package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p423w7.C11839C;
import p423w7.C11869z;

/* loaded from: classes.dex */
public final class GraphQLRequest {
    private final String query;
    private final C11869z variables;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GraphQLRequest$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public /* synthetic */ GraphQLRequest(int i8, String str, C11869z c11869z, AbstractC11581Z abstractC11581Z) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, GraphQLRequest$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.query = str;
        this.variables = c11869z;
    }

    public static /* synthetic */ GraphQLRequest copy$default(GraphQLRequest graphQLRequest, String str, C11869z c11869z, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = graphQLRequest.query;
        }
        if ((i8 & 2) != 0) {
            c11869z = graphQLRequest.variables;
        }
        return graphQLRequest.copy(str, c11869z);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GraphQLRequest graphQLRequest, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        interfaceC11322b.mo16149E(serialDescriptor, 0, graphQLRequest.query);
        interfaceC11322b.mo16154i(serialDescriptor, 1, C11839C.f50134a, graphQLRequest.variables);
    }

    public final String component1() {
        return this.query;
    }

    public final C11869z component2() {
        return this.variables;
    }

    public final GraphQLRequest copy(String str, C11869z c11869z) {
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(c11869z, "variables");
        return new GraphQLRequest(str, c11869z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphQLRequest)) {
            return false;
        }
        GraphQLRequest graphQLRequest = (GraphQLRequest) obj;
        return AbstractC5444k.m9023c(this.query, graphQLRequest.query) && AbstractC5444k.m9023c(this.variables, graphQLRequest.variables);
    }

    public final String getQuery() {
        return this.query;
    }

    public final C11869z getVariables() {
        return this.variables;
    }

    public int hashCode() {
        return this.variables.f50184m.hashCode() + (this.query.hashCode() * 31);
    }

    public String toString() {
        return "GraphQLRequest(query=" + this.query + ", variables=" + this.variables + ")";
    }

    public GraphQLRequest(String str, C11869z c11869z) {
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(c11869z, "variables");
        this.query = str;
        this.variables = c11869z;
    }
}
