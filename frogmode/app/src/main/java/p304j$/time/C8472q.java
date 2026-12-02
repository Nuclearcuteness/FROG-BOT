package p304j$.time;

import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import org.chromium.net.UrlRequest;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.format.DateTimeFormatter;
import p304j$.time.temporal.EnumC8476a;
import p304j$.util.Objects;

/* renamed from: j$.time.q */
/* loaded from: classes2.dex */
public final class C8472q implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* renamed from: a */
    public byte f36294a;

    /* renamed from: b */
    public Object f36295b;

    public C8472q() {
    }

    public C8472q(byte b8, Object obj) {
        this.f36294a = b8;
        this.f36295b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b8 = this.f36294a;
        Object obj = this.f36295b;
        objectOutput.writeByte(b8);
        switch (b8) {
            case 1:
                C8425d c8425d = (C8425d) obj;
                objectOutput.writeLong(c8425d.f36160a);
                objectOutput.writeInt(c8425d.f36161b);
                return;
            case 2:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.f36056a);
                objectOutput.writeInt(instant.f36057b);
                return;
            case 3:
                LocalDate localDate = (LocalDate) obj;
                objectOutput.writeInt(localDate.f36060a);
                objectOutput.writeByte(localDate.f36061b);
                objectOutput.writeByte(localDate.f36062c);
                return;
            case 4:
                ((LocalTime) obj).m14155h0(objectOutput);
                return;
            case 5:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                LocalDate localDate2 = localDateTime.f36065a;
                objectOutput.writeInt(localDate2.f36060a);
                objectOutput.writeByte(localDate2.f36061b);
                objectOutput.writeByte(localDate2.f36062c);
                localDateTime.f36066b.m14155h0(objectOutput);
                return;
            case 6:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                LocalDateTime localDateTime2 = zonedDateTime.f36092a;
                LocalDate localDate3 = localDateTime2.f36065a;
                objectOutput.writeInt(localDate3.f36060a);
                objectOutput.writeByte(localDate3.f36061b);
                objectOutput.writeByte(localDate3.f36062c);
                localDateTime2.f36066b.m14155h0(objectOutput);
                zonedDateTime.f36093b.m14188e0(objectOutput);
                zonedDateTime.f36094c.mo14180X(objectOutput);
                return;
            case 7:
                objectOutput.writeUTF(((C8475t) obj).f36301b);
                return;
            case 8:
                ((ZoneOffset) obj).m14188e0(objectOutput);
                return;
            case 9:
                C8470o c8470o = (C8470o) obj;
                c8470o.f36288a.m14155h0(objectOutput);
                c8470o.f36289b.m14188e0(objectOutput);
                return;
            case 10:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                LocalDateTime localDateTime3 = offsetDateTime.f36078a;
                LocalDate localDate4 = localDateTime3.f36065a;
                objectOutput.writeInt(localDate4.f36060a);
                objectOutput.writeByte(localDate4.f36061b);
                objectOutput.writeByte(localDate4.f36062c);
                localDateTime3.f36066b.m14155h0(objectOutput);
                offsetDateTime.f36079b.m14188e0(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((Year) obj).f36081a);
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                YearMonth yearMonth = (YearMonth) obj;
                objectOutput.writeInt(yearMonth.f36083a);
                objectOutput.writeByte(yearMonth.f36084b);
                return;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C8467l c8467l = (C8467l) obj;
                objectOutput.writeByte(c8467l.f36283a);
                objectOutput.writeByte(c8467l.f36284b);
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C8471p c8471p = (C8471p) obj;
                objectOutput.writeInt(c8471p.f36291a);
                objectOutput.writeInt(c8471p.f36292b);
                objectOutput.writeInt(c8471p.f36293c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        this.f36294a = readByte;
        this.f36295b = m14343a(readByte, objectInput);
    }

    /* renamed from: a */
    public static Serializable m14343a(byte b8, ObjectInput objectInput) {
        switch (b8) {
            case 1:
                C8425d c8425d = C8425d.f36159c;
                long readLong = objectInput.readLong();
                long readInt = objectInput.readInt();
                return C8425d.m14268q(AbstractC8385a.m14029O(readLong, AbstractC8385a.m14034T(readInt, 1000000000L)), (int) AbstractC8385a.m14033S(readInt, 1000000000L));
            case 2:
                Instant instant = Instant.f36055c;
                return Instant.m14085U(objectInput.readLong(), objectInput.readInt());
            case 3:
                LocalDate localDate = LocalDate.f36058d;
                return LocalDate.m14100of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return LocalTime.m14143d0(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.f36063c;
                LocalDate localDate2 = LocalDate.f36058d;
                return LocalDateTime.m14123V(LocalDate.m14100of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.m14143d0(objectInput));
            case 6:
                LocalDateTime localDateTime2 = LocalDateTime.f36063c;
                LocalDate localDate3 = LocalDate.f36058d;
                LocalDateTime m14123V = LocalDateTime.m14123V(LocalDate.m14100of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.m14143d0(objectInput));
                ZoneOffset m14187d0 = ZoneOffset.m14187d0(objectInput);
                ZoneId zoneId = (ZoneId) m14343a(objectInput.readByte(), objectInput);
                Objects.m14410a(zoneId, "zone");
                if (!(zoneId instanceof ZoneOffset) || m14187d0.equals(zoneId)) {
                    return new ZonedDateTime(m14123V, zoneId, m14187d0);
                }
                throw new IllegalArgumentException("ZoneId must match ZoneOffset");
            case 7:
                int i8 = C8475t.f36300d;
                return ZoneId.m14175U(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.m14187d0(objectInput);
            case 9:
                int i9 = C8470o.f36287c;
                return new C8470o(LocalTime.m14143d0(objectInput), ZoneOffset.m14187d0(objectInput));
            case 10:
                int i10 = OffsetDateTime.f36077c;
                LocalDate localDate4 = LocalDate.f36058d;
                return new OffsetDateTime(LocalDateTime.m14123V(LocalDate.m14100of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.m14143d0(objectInput)), ZoneOffset.m14187d0(objectInput));
            case 11:
                int i11 = Year.f36080b;
                return Year.m14164S(objectInput.readInt());
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                DateTimeFormatter dateTimeFormatter = YearMonth.f36082c;
                return YearMonth.m14168of(objectInput.readInt(), objectInput.readByte());
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int i12 = C8467l.f36282c;
                byte readByte = objectInput.readByte();
                byte readByte2 = objectInput.readByte();
                Month m14156V = Month.m14156V(readByte);
                Objects.m14410a(m14156V, "month");
                EnumC8476a.DAY_OF_MONTH.m14349S(readByte2);
                if (readByte2 <= m14156V.m14159U()) {
                    return new C8467l(m14156V.getValue(), readByte2);
                }
                throw new C8388b("Illegal value for DayOfMonth field, value " + ((int) readByte2) + " is not valid for month " + m14156V.name());
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C8471p c8471p = C8471p.f36290d;
                return C8471p.m14342a(objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f36295b;
    }
}
