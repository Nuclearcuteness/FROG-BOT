package p304j$.time;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import org.chromium.net.UrlRequest;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.util.C8573g;
import p304j$.util.C8574h;
import p304j$.util.C8576j;
import p304j$.util.function.BiConsumer$CC;
import p304j$.util.function.BiFunction$CC;
import p304j$.util.function.Function$CC;
import p304j$.util.stream.Collectors;

/* renamed from: j$.time.e */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8426e implements InterfaceC8487l, IntFunction, Supplier, BiConsumer, BinaryOperator, Function, DoubleBinaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f36162a;

    public /* synthetic */ C8426e(int i8) {
        this.f36162a = i8;
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f36162a) {
            case 17:
                break;
            case 20:
                break;
            case 26:
                break;
            case 27:
                break;
        }
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f36162a) {
        }
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    /* renamed from: andThen, reason: collision with other method in class */
    public /* synthetic */ Function mo19803andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Set set = Collectors.f36592a;
        return obj;
    }

    @Override // java.util.function.DoubleBinaryOperator
    public double applyAsDouble(double d8, double d9) {
        return Math.min(d8, d9);
    }

    public /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f36162a) {
            case 16:
                return new C8573g();
            case 17:
            case 18:
            case 20:
            default:
                return new LinkedHashSet();
            case 19:
                return new ArrayList();
            case 21:
                return new C8574h();
            case 22:
                return new C8576j();
        }
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public Temporal mo14077D(Temporal temporal) {
        EnumC8476a enumC8476a = EnumC8476a.DAY_OF_MONTH;
        return temporal.mo14089d(temporal.mo14080t(enumC8476a).f36342d, enumC8476a);
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        switch (this.f36162a) {
            case 18:
                Collection collection = (Collection) obj;
                Set set = Collectors.f36592a;
                collection.addAll((Collection) obj2);
                return collection;
            default:
                List list = (List) obj;
                Set set2 = Collectors.f36592a;
                list.addAll((List) obj2);
                return list;
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f36162a) {
            case 17:
                ((Collection) obj).add(obj2);
                break;
            case 20:
                ((List) obj).add(obj2);
                break;
            case 26:
                ((LinkedHashSet) obj).add(obj2);
                break;
            case 27:
                ((LinkedHashSet) obj).addAll((LinkedHashSet) obj2);
                break;
            default:
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                Collectors.m14489a(dArr, dArr2[0]);
                Collectors.m14489a(dArr, dArr2[1]);
                dArr[2] = dArr[2] + dArr2[2];
                break;
        }
    }

    /* renamed from: i */
    public Object m14269i(TemporalAccessor temporalAccessor) {
        switch (this.f36162a) {
            case 0:
                return Instant.m14084T(temporalAccessor);
            case 1:
                return LocalDate.m14095U(temporalAccessor);
            case 2:
                return LocalTime.m14140U(temporalAccessor);
            case 3:
                return OffsetDateTime.m14160S(temporalAccessor);
            case 4:
                return YearMonth.from(temporalAccessor);
            case 5:
                return ZonedDateTime.m14190S(temporalAccessor);
            case 6:
                ZoneId zoneId = (ZoneId) temporalAccessor.mo14081w(AbstractC8491p.f36332a);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 7:
            default:
                EnumC8476a enumC8476a = EnumC8476a.NANO_OF_DAY;
                if (temporalAccessor.mo14078g(enumC8476a)) {
                    return LocalTime.m14142X(temporalAccessor.mo14082x(enumC8476a));
                }
                return null;
            case 8:
                return (ZoneId) temporalAccessor.mo14081w(AbstractC8491p.f36332a);
            case 9:
                return (InterfaceC8409k) temporalAccessor.mo14081w(AbstractC8491p.f36333b);
            case 10:
                return (InterfaceC8492q) temporalAccessor.mo14081w(AbstractC8491p.f36334c);
            case 11:
                EnumC8476a enumC8476a2 = EnumC8476a.OFFSET_SECONDS;
                if (temporalAccessor.mo14078g(enumC8476a2)) {
                    return ZoneOffset.m14185b0(temporalAccessor.mo14079q(enumC8476a2));
                }
                return null;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ZoneId zoneId2 = (ZoneId) temporalAccessor.mo14081w(AbstractC8491p.f36332a);
                return zoneId2 != null ? zoneId2 : (ZoneId) temporalAccessor.mo14081w(AbstractC8491p.f36335d);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                EnumC8476a enumC8476a3 = EnumC8476a.EPOCH_DAY;
                if (temporalAccessor.mo14078g(enumC8476a3)) {
                    return LocalDate.m14097c0(temporalAccessor.mo14082x(enumC8476a3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f36162a) {
            case 8:
                return "ZoneId";
            case 9:
                return "Chronology";
            case 10:
                return "Precision";
            case 11:
                return "ZoneOffset";
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return "Zone";
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return "LocalDate";
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return "LocalTime";
            default:
                return super.toString();
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i8) {
        return new Object[i8];
    }
}
