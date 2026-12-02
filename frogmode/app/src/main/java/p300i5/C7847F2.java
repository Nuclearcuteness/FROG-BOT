package p300i5;

import java.util.ArrayList;
import p195W6.AbstractC5444k;

/* renamed from: i5.F2 */
/* loaded from: classes3.dex */
public final class C7847F2 {

    /* renamed from: a */
    public final ArrayList f32227a;

    /* renamed from: b */
    public final C7837E2 f32228b;

    public C7847F2(ArrayList arrayList, C7837E2 c7837e2) {
        AbstractC5444k.m9028h(c7837e2, "selected");
        this.f32227a = arrayList;
        this.f32228b = c7837e2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7847F2)) {
            return false;
        }
        C7847F2 c7847f2 = (C7847F2) obj;
        return this.f32227a.equals(c7847f2.f32227a) && AbstractC5444k.m9023c(this.f32228b, c7847f2.f32228b);
    }

    public final int hashCode() {
        return this.f32228b.hashCode() + (this.f32227a.hashCode() * 31);
    }

    public final String toString() {
        return "PlayerAudioSwitch(choices=" + this.f32227a + ", selected=" + this.f32228b + ")";
    }
}
