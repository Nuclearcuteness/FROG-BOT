package com.anilili.data.model;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p119N6.InterfaceC3207a;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p414v7.C11621v;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class WatchedFilter {
    private static final /* synthetic */ InterfaceC3207a $ENTRIES;
    private static final /* synthetic */ WatchedFilter[] $VALUES;
    private static final InterfaceC0908g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String description;
    private final String label;
    private final String storedValue;
    public static final WatchedFilter OFF = new WatchedFilter("OFF", 0, "off", "Show everything", "Watched titles stay in the results");
    public static final WatchedFilter COMPLETED = new WatchedFilter("COMPLETED", 1, "completed", "Hide completed", "Titles you finished, on your list or on this device");
    public static final WatchedFilter STARTED = new WatchedFilter("STARTED", 2, "started", "Hide anything I've watched", "Also in progress, paused and dropped titles");

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) WatchedFilter.$cachedSerializer$delegate.getValue();
        }

        public final WatchedFilter fromStored(String str) {
            Object obj;
            Iterator<E> it = WatchedFilter.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC5444k.m9023c(((WatchedFilter) obj).getStoredValue(), str)) {
                    break;
                }
            }
            WatchedFilter watchedFilter = (WatchedFilter) obj;
            return watchedFilter == null ? WatchedFilter.OFF : watchedFilter;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ WatchedFilter[] $values() {
        return new WatchedFilter[]{OFF, COMPLETED, STARTED};
    }

    static {
        WatchedFilter[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC12295c.m19540q($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(7));
    }

    private WatchedFilter(String str, int i8, String str2, String str3, String str4) {
        this.storedValue = str2;
        this.label = str3;
        this.description = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _init_$_anonymous_() {
        WatchedFilter[] values = values();
        AbstractC5444k.m9028h(values, "values");
        return new C11621v("com.anilili.data.model.WatchedFilter", values);
    }

    public static InterfaceC3207a getEntries() {
        return $ENTRIES;
    }

    public static WatchedFilter valueOf(String str) {
        return (WatchedFilter) Enum.valueOf(WatchedFilter.class, str);
    }

    public static WatchedFilter[] values() {
        return (WatchedFilter[]) $VALUES.clone();
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getStoredValue() {
        return this.storedValue;
    }
}
