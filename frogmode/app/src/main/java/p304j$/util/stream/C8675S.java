package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.function.ToLongFunction;
import org.chromium.net.UrlRequest;
import p304j$.util.C8576j;
import p304j$.util.function.BiConsumer$CC;
import p304j$.util.function.BiFunction$CC;
import p304j$.util.function.Consumer$CC;
import p442z0.AbstractC12295c;

/* renamed from: j$.util.stream.S */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8675S implements BiConsumer, ObjLongConsumer, LongBinaryOperator, ToLongFunction, IntFunction, LongFunction, Supplier, Consumer, BinaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f36711a;

    public /* synthetic */ C8675S(int i8) {
        this.f36711a = i8;
    }

    private final void accept$j$$util$stream$Node$$ExternalSyntheticLambda0(Object obj) {
    }

    /* renamed from: accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda0 */
    private final void m14532x10ce6cf0(Object obj) {
    }

    /* renamed from: accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda1 */
    private final void m14533x10ce6cf1(Object obj) {
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void m14499q(Object obj) {
        int i8 = this.f36711a;
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f36711a) {
            case 0:
                break;
            case 4:
                break;
        }
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f36711a) {
        }
        return BiFunction$CC.$default$andThen(this, function);
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f36711a) {
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                break;
            case 25:
                break;
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j8) {
        switch (this.f36711a) {
            case 6:
                return Long.valueOf(j8);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return AbstractC8808s1.m14625G(j8);
            case 16:
                return AbstractC8808s1.m14633O(j8);
            default:
                return AbstractC8808s1.m14634P(j8);
        }
    }

    @Override // java.util.function.LongBinaryOperator
    public long applyAsLong(long j8, long j9) {
        switch (this.f36711a) {
            case 2:
                return Math.min(j8, j9);
            case 10:
                return Math.max(j8, j9);
            default:
                return j8 + j9;
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i8) {
        switch (this.f36711a) {
            case 5:
                return new Long[i8];
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return new Object[i8];
            case 21:
                return new Object[i8];
            case 22:
                return new Integer[i8];
            case 23:
                return new Long[i8];
            case 24:
                return new Double[i8];
            case 27:
                return new Integer[i8];
            case 28:
                return new Integer[i8];
            default:
                return new Long[i8];
        }
    }

    @Override // java.util.function.ToLongFunction
    public long applyAsLong(Object obj) {
        return ((Long) obj).longValue();
    }

    @Override // java.util.function.Supplier
    public Object get() {
        return new long[2];
    }

    @Override // java.util.function.ObjLongConsumer
    public void accept(Object obj, long j8) {
        switch (this.f36711a) {
            case 1:
                ((C8576j) obj).accept(j8);
                break;
            default:
                long[] jArr = (long[]) obj;
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + j8;
                break;
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f36711a) {
            case 0:
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                jArr[0] = jArr[0] + jArr2[0];
                jArr[1] = jArr[1] + jArr2[1];
                break;
            case 4:
                ((C8576j) obj).m14462b((C8576j) obj2);
                break;
            default:
                long[] jArr3 = (long[]) obj;
                long[] jArr4 = (long[]) obj2;
                jArr3[0] = jArr3[0] + jArr4[0];
                jArr3[1] = jArr3[1] + jArr4[1];
                break;
        }
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        switch (this.f36711a) {
            case AbstractC12295c.f51960e /* 15 */:
                return new C8637K0((InterfaceC8832x0) obj, (InterfaceC8832x0) obj2);
            case 16:
            case 18:
            default:
                return new C8657O0((InterfaceC8602D0) obj, (InterfaceC8602D0) obj2);
            case 17:
                return new C8642L0((InterfaceC8842z0) obj, (InterfaceC8842z0) obj2);
            case 19:
                return new C8647M0((InterfaceC8592B0) obj, (InterfaceC8592B0) obj2);
        }
    }
}
