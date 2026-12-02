package p403u3;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p134P5.C3563z;
import p159S4.AbstractC4069E1;

/* renamed from: u3.O */
/* loaded from: classes3.dex */
public final class C11269O implements Parcelable {
    public static final Parcelable.Creator<C11269O> CREATOR = new C3563z(21);

    /* renamed from: m */
    public final C11262H f47917m;

    /* renamed from: n */
    public final long f47918n;

    /* renamed from: o */
    public MediaSession.QueueItem f47919o;

    public C11269O(MediaSession.QueueItem queueItem, C11262H c11262h, long j8) {
        if (j8 == -1) {
            throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
        }
        this.f47917m = c11262h;
        this.f47918n = j8;
        this.f47919o = queueItem;
    }

    /* renamed from: a */
    public static ArrayList m18491a(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) it.next();
            arrayList.add(new C11269O(queueItem, C11262H.m18478a(queueItem.getDescription()), queueItem.getQueueId()));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
        sb.append(this.f47917m);
        sb.append(", Id=");
        return AbstractC4069E1.m7230p(this.f47918n, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        this.f47917m.writeToParcel(parcel, i8);
        parcel.writeLong(this.f47918n);
    }

    public C11269O(Parcel parcel) {
        this.f47917m = C11262H.CREATOR.createFromParcel(parcel);
        this.f47918n = parcel.readLong();
    }
}
