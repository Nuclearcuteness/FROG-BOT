package p329l5;

import com.anilili.data.model.StreamItem;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: l5.b */
/* loaded from: classes3.dex */
public final class C9831b implements InterfaceC9841c {

    /* renamed from: a */
    public final StreamItem f41756a;

    /* renamed from: b */
    public final String f41757b;

    public C9831b(StreamItem streamItem) {
        AbstractC5444k.m9028h(streamItem, "stream");
        this.f41756a = streamItem;
        this.f41757b = AbstractC5147m.m8427F("video:", streamItem.getUrl());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9831b) && AbstractC5444k.m9023c(this.f41756a, ((C9831b) obj).f41756a);
    }

    @Override // p329l5.InterfaceC9841c
    public final String getKey() {
        return this.f41757b;
    }

    public final int hashCode() {
        return this.f41756a.hashCode();
    }

    public final String toString() {
        return "Video(stream=" + this.f41756a + ")";
    }
}
