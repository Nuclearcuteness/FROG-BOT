package p404u4;

import p290h4.C7584o;
import p299i4.EnumC7783f;
import p380r4.AbstractC10782i;
import p380r4.C10789p;

/* renamed from: u4.a */
/* loaded from: classes.dex */
public final class C11308a implements InterfaceC11312e {

    /* renamed from: b */
    public final int f48027b;

    public C11308a(int i8) {
        this.f48027b = i8;
        if (i8 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // p404u4.InterfaceC11312e
    /* renamed from: a */
    public final InterfaceC11313f mo18533a(C7584o c7584o, AbstractC10782i abstractC10782i) {
        return !(abstractC10782i instanceof C10789p) ? new C11311d(c7584o, abstractC10782i) : ((C10789p) abstractC10782i).f45953c == EnumC7783f.f31899m ? new C11311d(c7584o, abstractC10782i) : new C11309b(c7584o, abstractC10782i, this.f48027b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11308a) {
            return this.f48027b == ((C11308a) obj).f48027b;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f48027b * 31) + 1237;
    }
}
