package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p140Q3.AbstractC3657b;
import p140Q3.C3658c;
import p140Q3.InterfaceC3659d;

/* loaded from: classes3.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC3657b abstractC3657b) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC3659d interfaceC3659d = remoteActionCompat.f24560a;
        boolean z8 = true;
        if (abstractC3657b.mo6824e(1)) {
            interfaceC3659d = abstractC3657b.m6827h();
        }
        remoteActionCompat.f24560a = (IconCompat) interfaceC3659d;
        CharSequence charSequence = remoteActionCompat.f24561b;
        if (abstractC3657b.mo6824e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C3658c) abstractC3657b).f13275e);
        }
        remoteActionCompat.f24561b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f24562c;
        if (abstractC3657b.mo6824e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C3658c) abstractC3657b).f13275e);
        }
        remoteActionCompat.f24562c = charSequence2;
        remoteActionCompat.f24563d = (PendingIntent) abstractC3657b.m6826g(remoteActionCompat.f24563d, 4);
        boolean z9 = remoteActionCompat.f24564e;
        if (abstractC3657b.mo6824e(5)) {
            z9 = ((C3658c) abstractC3657b).f13275e.readInt() != 0;
        }
        remoteActionCompat.f24564e = z9;
        boolean z10 = remoteActionCompat.f24565f;
        if (!abstractC3657b.mo6824e(6)) {
            z8 = z10;
        } else if (((C3658c) abstractC3657b).f13275e.readInt() == 0) {
            z8 = false;
        }
        remoteActionCompat.f24565f = z8;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC3657b abstractC3657b) {
        abstractC3657b.getClass();
        IconCompat iconCompat = remoteActionCompat.f24560a;
        abstractC3657b.mo6828i(1);
        abstractC3657b.m6831l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f24561b;
        abstractC3657b.mo6828i(2);
        Parcel parcel = ((C3658c) abstractC3657b).f13275e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f24562c;
        abstractC3657b.mo6828i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        abstractC3657b.m6830k(remoteActionCompat.f24563d, 4);
        boolean z8 = remoteActionCompat.f24564e;
        abstractC3657b.mo6828i(5);
        parcel.writeInt(z8 ? 1 : 0);
        boolean z9 = remoteActionCompat.f24565f;
        abstractC3657b.mo6828i(6);
        parcel.writeInt(z9 ? 1 : 0);
    }
}
