package androidx.mediarouter.app;

import java.util.Comparator;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.d */
/* loaded from: classes3.dex */
public final class C6254d implements Comparator {

    /* renamed from: n */
    public static final C6254d f25120n = new C6254d(0);

    /* renamed from: o */
    public static final C6254d f25121o = new C6254d(1);

    /* renamed from: p */
    public static final C6254d f25122p = new C6254d(2);

    /* renamed from: m */
    public final /* synthetic */ int f25123m;

    public /* synthetic */ C6254d(int i8) {
        this.f25123m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f25123m) {
        }
        return ((C12066A) obj).f50910d.compareToIgnoreCase(((C12066A) obj2).f50910d);
    }
}
