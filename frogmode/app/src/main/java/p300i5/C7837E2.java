package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.SourceVariant;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: i5.E2 */
/* loaded from: classes3.dex */
public final class C7837E2 {

    /* renamed from: a */
    public final Category f32142a;

    /* renamed from: b */
    public final String f32143b;

    /* renamed from: c */
    public final SourceVariant f32144c;

    public C7837E2(Category category, String str, SourceVariant sourceVariant) {
        AbstractC5444k.m9028h(category, "category");
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        this.f32142a = category;
        this.f32143b = str;
        this.f32144c = sourceVariant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7837E2)) {
            return false;
        }
        C7837E2 c7837e2 = (C7837E2) obj;
        return this.f32142a == c7837e2.f32142a && AbstractC5444k.m9023c(this.f32143b, c7837e2.f32143b) && this.f32144c == c7837e2.f32144c;
    }

    public final int hashCode() {
        return this.f32144c.hashCode() + AbstractC0203L.m503d(this.f32142a.hashCode() * 31, 31, this.f32143b);
    }

    public final String toString() {
        return "PlayerAudioChoice(category=" + this.f32142a + ", provider=" + this.f32143b + ", variant=" + this.f32144c + ")";
    }
}
