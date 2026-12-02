package p408v0;

import java.util.ArrayList;
import java.util.List;
import p050F6.C1157z;

/* renamed from: v0.e */
/* loaded from: classes.dex */
public final class C11426e {

    /* renamed from: a */
    public final String f48509a;

    /* renamed from: b */
    public final float f48510b;

    /* renamed from: c */
    public final float f48511c;

    /* renamed from: d */
    public final float f48512d;

    /* renamed from: e */
    public final float f48513e;

    /* renamed from: f */
    public final float f48514f;

    /* renamed from: g */
    public final float f48515g;

    /* renamed from: h */
    public final float f48516h;

    /* renamed from: i */
    public final List f48517i;

    /* renamed from: j */
    public final ArrayList f48518j;

    public C11426e(String str, float f8, float f9, float f10, float f11, float f12, float f13, float f14, List list, int i8) {
        str = (i8 & 1) != 0 ? "" : str;
        f8 = (i8 & 2) != 0 ? 0.0f : f8;
        f9 = (i8 & 4) != 0 ? 0.0f : f9;
        f10 = (i8 & 8) != 0 ? 0.0f : f10;
        f11 = (i8 & 16) != 0 ? 1.0f : f11;
        f12 = (i8 & 32) != 0 ? 1.0f : f12;
        f13 = (i8 & 64) != 0 ? 0.0f : f13;
        f14 = (i8 & 128) != 0 ? 0.0f : f14;
        if ((i8 & 256) != 0) {
            int i9 = AbstractC11418H.f48460a;
            list = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        this.f48509a = str;
        this.f48510b = f8;
        this.f48511c = f9;
        this.f48512d = f10;
        this.f48513e = f11;
        this.f48514f = f12;
        this.f48515g = f13;
        this.f48516h = f14;
        this.f48517i = list;
        this.f48518j = arrayList;
    }
}
