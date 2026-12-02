package p178U7;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.WeakHashMap;
import java.util.function.Supplier;
import p187V7.AbstractC5065q;
import p187V7.C5066r;
import p187V7.C5072x;
import p205X7.C5682e;

/* renamed from: U7.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4807b implements Supplier {

    /* renamed from: a */
    public final /* synthetic */ int f19065a;

    public /* synthetic */ C4807b(int i8) {
        this.f19065a = i8;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f19065a) {
            case 0:
                return new SoftReference(new ArrayDeque());
            case 1:
                return new StringBuilder(1024);
            case 2:
                return new char[2];
            case 3:
                return new String[Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN];
            case 4:
                return new char[2048];
            case 5:
                return new C5682e();
            case 6:
                return new WeakHashMap();
            default:
                return new C5066r(new C5072x(""), AbstractC5065q.class);
        }
    }
}
