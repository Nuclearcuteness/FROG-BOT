package p012B3;

import android.util.SparseBooleanArray;
import java.util.ArrayList;
import p384s.C10825e;

/* renamed from: B3.g */
/* loaded from: classes3.dex */
public final class C0337g {

    /* renamed from: e */
    public static final C0334d f1121e = new C0334d();

    /* renamed from: a */
    public final ArrayList f1122a;

    /* renamed from: d */
    public final C0336f f1125d;

    /* renamed from: c */
    public final SparseBooleanArray f1124c = new SparseBooleanArray();

    /* renamed from: b */
    public final C10825e f1123b = new C10825e(0);

    public C0337g(ArrayList arrayList, ArrayList arrayList2) {
        this.f1122a = arrayList;
        int size = arrayList.size();
        int i8 = Integer.MIN_VALUE;
        C0336f c0336f = null;
        for (int i9 = 0; i9 < size; i9++) {
            C0336f c0336f2 = (C0336f) arrayList.get(i9);
            int i10 = c0336f2.f1116e;
            if (i10 > i8) {
                c0336f = c0336f2;
                i8 = i10;
            }
        }
        this.f1125d = c0336f;
    }
}
