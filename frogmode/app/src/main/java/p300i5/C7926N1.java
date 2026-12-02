package p300i5;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.StreamItem;
import java.util.Comparator;
import p041E6.C0911j;
import p442z0.AbstractC12295c;

/* renamed from: i5.N1 */
/* loaded from: classes3.dex */
public final class C7926N1 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f32925m;

    public /* synthetic */ C7926N1(int i8) {
        this.f32925m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f32925m) {
            case 0:
                StreamItem streamItem = (StreamItem) obj2;
                Integer height = streamItem.getHeight();
                if (height == null) {
                    height = AbstractC8276x5.m13817Y(streamItem.getQuality());
                }
                StreamItem streamItem2 = (StreamItem) obj;
                Integer height2 = streamItem2.getHeight();
                if (height2 == null) {
                    height2 = AbstractC8276x5.m13817Y(streamItem2.getQuality());
                }
                return AbstractC12295c.m19535l(height, height2);
            case 1:
                return AbstractC12295c.m19535l(Long.valueOf(((C8284y3) obj).f35741b), Long.valueOf(((C8284y3) obj2).f35741b));
            case 2:
                return AbstractC12295c.m19535l(Integer.valueOf(((Number) ((C0911j) obj2).f3269n).intValue()), Integer.valueOf(((Number) ((C0911j) obj).f3269n).intValue()));
            default:
                return AbstractC12295c.m19535l(Double.valueOf(((EpisodeItem) obj).getNumber()), Double.valueOf(((EpisodeItem) obj2).getNumber()));
        }
    }
}
