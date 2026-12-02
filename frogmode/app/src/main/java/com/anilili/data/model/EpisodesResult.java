package com.anilili.data.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import p005A4.C0159g;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class EpisodesResult {
    private final List<String> cutOff;
    private final List<ProviderData> providers;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0159g(26))};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return EpisodesResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public /* synthetic */ EpisodesResult(int i8, List list, AbstractC11581Z abstractC11581Z) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, EpisodesResult$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.providers = list;
        this.cutOff = C1157z.f3959m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(ProviderData$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EpisodesResult copy$default(EpisodesResult episodesResult, List list, List list2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = episodesResult.providers;
        }
        if ((i8 & 2) != 0) {
            list2 = episodesResult.cutOff;
        }
        return episodesResult.copy(list, list2);
    }

    public static /* synthetic */ void getCutOff$annotations() {
    }

    public final boolean carriesEpisode(double d8) {
        List<ProviderData> list = this.providers;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (ProviderData providerData : list) {
            List<EpisodeItem> sub = providerData.getSub();
            if (!(sub instanceof Collection) || !sub.isEmpty()) {
                Iterator<T> it = sub.iterator();
                while (it.hasNext()) {
                    if (((EpisodeItem) it.next()).getNumber() == d8) {
                        return true;
                    }
                }
            }
            List<EpisodeItem> dub = providerData.getDub();
            if (!(dub instanceof Collection) || !dub.isEmpty()) {
                Iterator<T> it2 = dub.iterator();
                while (it2.hasNext()) {
                    if (((EpisodeItem) it2.next()).getNumber() == d8) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final List<ProviderData> component1() {
        return this.providers;
    }

    public final List<String> component2() {
        return this.cutOff;
    }

    public final EpisodesResult copy(List<ProviderData> list, List<String> list2) {
        AbstractC5444k.m9028h(list, "providers");
        AbstractC5444k.m9028h(list2, "cutOff");
        return new EpisodesResult(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EpisodesResult)) {
            return false;
        }
        EpisodesResult episodesResult = (EpisodesResult) obj;
        return AbstractC5444k.m9023c(this.providers, episodesResult.providers) && AbstractC5444k.m9023c(this.cutOff, episodesResult.cutOff);
    }

    public final List<String> getCutOff() {
        return this.cutOff;
    }

    public final Double getLastEpisodeNumber() {
        Double valueOf;
        Double valueOf2;
        Double valueOf3;
        Double valueOf4;
        Double valueOf5;
        Iterator<T> it = this.providers.iterator();
        if (it.hasNext()) {
            ProviderData providerData = (ProviderData) it.next();
            Iterator<T> it2 = providerData.getSub().iterator();
            if (it2.hasNext()) {
                double number = ((EpisodeItem) it2.next()).getNumber();
                while (it2.hasNext()) {
                    number = Math.max(number, ((EpisodeItem) it2.next()).getNumber());
                }
                valueOf = Double.valueOf(number);
            } else {
                valueOf = null;
            }
            double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
            Iterator<T> it3 = providerData.getDub().iterator();
            if (it3.hasNext()) {
                double number2 = ((EpisodeItem) it3.next()).getNumber();
                while (it3.hasNext()) {
                    number2 = Math.max(number2, ((EpisodeItem) it3.next()).getNumber());
                }
                valueOf2 = Double.valueOf(number2);
            } else {
                valueOf2 = null;
            }
            double max = Math.max(doubleValue, valueOf2 != null ? valueOf2.doubleValue() : 0.0d);
            while (it.hasNext()) {
                ProviderData providerData2 = (ProviderData) it.next();
                Iterator<T> it4 = providerData2.getSub().iterator();
                if (it4.hasNext()) {
                    double number3 = ((EpisodeItem) it4.next()).getNumber();
                    while (it4.hasNext()) {
                        number3 = Math.max(number3, ((EpisodeItem) it4.next()).getNumber());
                    }
                    valueOf4 = Double.valueOf(number3);
                } else {
                    valueOf4 = null;
                }
                double doubleValue2 = valueOf4 != null ? valueOf4.doubleValue() : 0.0d;
                Iterator<T> it5 = providerData2.getDub().iterator();
                if (it5.hasNext()) {
                    double number4 = ((EpisodeItem) it5.next()).getNumber();
                    while (it5.hasNext()) {
                        number4 = Math.max(number4, ((EpisodeItem) it5.next()).getNumber());
                    }
                    valueOf5 = Double.valueOf(number4);
                } else {
                    valueOf5 = null;
                }
                max = Math.max(max, Math.max(doubleValue2, valueOf5 != null ? valueOf5.doubleValue() : 0.0d));
            }
            valueOf3 = Double.valueOf(max);
        } else {
            valueOf3 = null;
        }
        if (valueOf3 == null || valueOf3.doubleValue() <= 0.0d) {
            return null;
        }
        return valueOf3;
    }

    public final List<String> getProviderNames() {
        List<ProviderData> list = this.providers;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProviderData) it.next()).getName());
        }
        return arrayList;
    }

    public final List<ProviderData> getProviders() {
        return this.providers;
    }

    public int hashCode() {
        return this.cutOff.hashCode() + (this.providers.hashCode() * 31);
    }

    public final boolean isEmpty() {
        List<ProviderData> list = this.providers;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (ProviderData providerData : list) {
            if (!providerData.getSub().isEmpty() || !providerData.getDub().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final ProviderData provider(String str) {
        Object obj;
        AbstractC5444k.m9028h(str, "name");
        Iterator<T> it = this.providers.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC5444k.m9023c(((ProviderData) obj).getName(), str)) {
                break;
            }
        }
        return (ProviderData) obj;
    }

    public String toString() {
        return "EpisodesResult(providers=" + this.providers + ", cutOff=" + this.cutOff + ")";
    }

    public EpisodesResult(List<ProviderData> list, List<String> list2) {
        AbstractC5444k.m9028h(list, "providers");
        AbstractC5444k.m9028h(list2, "cutOff");
        this.providers = list;
        this.cutOff = list2;
    }

    public /* synthetic */ EpisodesResult(List list, List list2, int i8, AbstractC5439f abstractC5439f) {
        this(list, (i8 & 2) != 0 ? C1157z.f3959m : list2);
    }
}
