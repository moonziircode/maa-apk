package androidx.camera.camera2.b;

import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.view.WindowManager;
import androidx.camera.a.a.ax;
import androidx.camera.a.a.ay;
import androidx.camera.a.a.az;
import androidx.camera.a.a.bc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Size f1475a = new Size(1920, 1080);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Size f1476b = new Size(640, 480);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Size f1477c = new Size(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Size f1478d = new Size(1920, 1080);
    private static final Size e = new Size(720, 480);
    private static final Rational f = new Rational(4, 3);
    private static final Rational g = new Rational(3, 4);
    private static final Rational h = new Rational(16, 9);
    private static final Rational i = new Rational(9, 16);
    private final String l;
    private final androidx.camera.camera2.b.b m;
    private final androidx.camera.camera2.b.a.e n;
    private final androidx.camera.camera2.b.a.c.c o;
    private final int p;
    private final boolean q;
    private az u;
    private final List<ax> j = new ArrayList();
    private final Map<Integer, Size> k = new HashMap();
    private final Map<Integer, List<Size>> r = new HashMap();
    private boolean s = false;
    private boolean t = false;
    private Map<Integer, Size[]> v = new HashMap();

    private void i() {
    }

    ad(Context context, String str, androidx.camera.camera2.b.a.k kVar, androidx.camera.camera2.b.b bVar) throws androidx.camera.a.n {
        String str2 = (String) androidx.core.f.f.a(str);
        this.l = str2;
        this.m = (androidx.camera.camera2.b.b) androidx.core.f.f.a(bVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.o = new androidx.camera.camera2.b.a.c.c(str);
        try {
            androidx.camera.camera2.b.a.e eVarA = kVar.a(str2);
            this.n = eVarA;
            Integer num = (Integer) eVarA.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.p = num != null ? num.intValue() : 2;
            this.q = g();
            h();
            b(windowManager);
            i();
        } catch (androidx.camera.camera2.b.a.a e2) {
            throw r.a(e2);
        }
    }

    boolean a(List<ay> list) {
        Iterator<ax> it = this.j.iterator();
        boolean zA = false;
        while (it.hasNext() && !(zA = it.next().a(list))) {
        }
        return zA;
    }

    ay a(int i2, Size size) {
        ay.b bVar;
        ay.a aVar = ay.a.NOT_SUPPORT;
        if (i2 == 35) {
            bVar = ay.b.YUV;
        } else if (i2 == 256) {
            bVar = ay.b.JPEG;
        } else if (i2 == 32) {
            bVar = ay.b.RAW;
        } else {
            bVar = ay.b.PRIV;
        }
        Size sizeB = b(i2);
        if (size.getWidth() * size.getHeight() <= this.u.a().getWidth() * this.u.a().getHeight()) {
            aVar = ay.a.ANALYSIS;
        } else if (size.getWidth() * size.getHeight() <= this.u.b().getWidth() * this.u.b().getHeight()) {
            aVar = ay.a.PREVIEW;
        } else if (size.getWidth() * size.getHeight() <= this.u.c().getWidth() * this.u.c().getHeight()) {
            aVar = ay.a.RECORD;
        } else if (size.getWidth() * size.getHeight() <= sizeB.getWidth() * sizeB.getHeight()) {
            aVar = ay.a.MAXIMUM;
        }
        return ay.a(bVar, aVar);
    }

    Map<bc<?>, Size> a(List<ay> list, List<bc<?>> list2) {
        HashMap map = new HashMap();
        List<Integer> listB = b(list2);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(a(list2.get(it.next().intValue())));
        }
        Iterator<List<Size>> it2 = d(arrayList).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            List<Size> next = it2.next();
            ArrayList arrayList2 = new ArrayList(list);
            for (int i2 = 0; i2 < next.size(); i2++) {
                arrayList2.add(a(list2.get(listB.get(i2).intValue()).d(), next.get(i2)));
            }
            if (a(arrayList2)) {
                for (bc<?> bcVar : list2) {
                    map.put(bcVar, next.get(listB.indexOf(Integer.valueOf(list2.indexOf(bcVar)))));
                }
            }
        }
        return map;
    }

    private Rational a(androidx.camera.a.a.af afVar) {
        Rational rational;
        int iA = new androidx.camera.camera2.b.a.c.g().a(afVar, this.l, this.n);
        if (iA == 0) {
            rational = this.q ? f : g;
        } else if (iA == 1) {
            rational = this.q ? h : i;
        } else {
            if (iA == 2) {
                Size sizeB = b(256);
                return new Rational(sizeB.getWidth(), sizeB.getHeight());
            }
            if (iA != 3) {
                return null;
            }
            Size sizeB2 = b(afVar);
            if (!afVar.h()) {
                if (sizeB2 != null) {
                    return new Rational(sizeB2.getWidth(), sizeB2.getHeight());
                }
                return null;
            }
            int i2 = afVar.i();
            if (i2 == 0) {
                rational = this.q ? f : g;
            } else if (i2 == 1) {
                rational = this.q ? h : i;
            } else {
                androidx.camera.a.ai.d("SupportedSurfaceCombination", "Undefined target aspect ratio: " + i2);
                return null;
            }
        }
        return rational;
    }

    private Size b(int i2) {
        Size size = this.k.get(Integer.valueOf(i2));
        if (size != null) {
            return size;
        }
        Size sizeA = a(i2);
        this.k.put(Integer.valueOf(i2), sizeA);
        return sizeA;
    }

    private List<Integer> b(List<bc<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<bc<?>> it = list.iterator();
        while (it.hasNext()) {
            int iC = it.next().c(0);
            if (!arrayList2.contains(Integer.valueOf(iC))) {
                arrayList2.add(Integer.valueOf(iC));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            for (bc<?> bcVar : list) {
                if (iIntValue == bcVar.c(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(bcVar)));
                }
            }
        }
        return arrayList;
    }

    List<Size> a(bc<?> bcVar) {
        int iD = bcVar.d();
        androidx.camera.a.a.af afVar = (androidx.camera.a.a.af) bcVar;
        Size[] sizeArrA = a(iD, afVar);
        if (sizeArrA == null) {
            sizeArrA = d(iD);
        }
        ArrayList arrayList = new ArrayList();
        Size sizeC = afVar.c((Size) null);
        Size sizeA = a(iD);
        if (sizeC == null || a(sizeA) < a(sizeC)) {
            sizeC = sizeA;
        }
        Arrays.sort(sizeArrA, new b(true));
        Size sizeB = b(afVar);
        Size size = f1476b;
        int iA = a(size);
        if (a(sizeC) < iA) {
            size = f1477c;
        } else if (sizeB != null && a(sizeB) < iA) {
            size = sizeB;
        }
        for (Size size2 : sizeArrA) {
            if (a(size2) <= a(sizeC) && a(size2) >= a(size) && !arrayList.contains(size2)) {
                arrayList.add(size2);
            }
        }
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Can not get supported output size under supported maximum for the format: " + iD);
        }
        Rational rationalA = a(afVar);
        if (sizeB == null) {
            sizeB = afVar.b((Size) null);
        }
        ArrayList arrayList2 = new ArrayList();
        new HashMap();
        if (rationalA == null) {
            arrayList2.addAll(arrayList);
            if (sizeB != null) {
                a(arrayList2, sizeB);
            }
        } else {
            Map<Rational, List<Size>> mapC = c(arrayList);
            if (sizeB != null) {
                Iterator<Rational> it = mapC.keySet().iterator();
                while (it.hasNext()) {
                    a(mapC.get(it.next()), sizeB);
                }
            }
            ArrayList arrayList3 = new ArrayList(mapC.keySet());
            Collections.sort(arrayList3, new a(rationalA));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                for (Size size3 : mapC.get((Rational) it2.next())) {
                    if (!arrayList2.contains(size3)) {
                        arrayList2.add(size3);
                    }
                }
            }
        }
        return arrayList2;
    }

    private Size b(androidx.camera.a.a.af afVar) {
        return a(afVar.a((Size) null), afVar.a_(0));
    }

    private Size a(Size size, int i2) {
        return (size == null || !c(i2)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    private boolean c(int i2) {
        Integer num = (Integer) this.n.a(CameraCharacteristics.SENSOR_ORIENTATION);
        androidx.core.f.f.a(num, "Camera HAL in bad state, unable to retrieve the SENSOR_ORIENTATION");
        int iA = androidx.camera.a.a.a.b.a(i2);
        Integer num2 = (Integer) this.n.a(CameraCharacteristics.LENS_FACING);
        androidx.core.f.f.a(num2, "Camera HAL in bad state, unable to retrieve the LENS_FACING");
        int iA2 = androidx.camera.a.a.a.b.a(iA, num.intValue(), 1 == num2.intValue());
        return iA2 == 90 || iA2 == 270;
    }

    private boolean g() {
        Size size = (Size) this.n.a(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
        return size == null || size.getWidth() >= size.getHeight();
    }

    static boolean a(Size size, Rational rational) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (a(size) >= a(f1476b)) {
            return b(size, rational);
        }
        return false;
    }

    private static boolean b(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i2 = width % 16;
        if (i2 == 0 && height % 16 == 0) {
            return a(Math.max(0, height + (-16)), width, rational) || a(Math.max(0, width + (-16)), height, rational2);
        }
        if (i2 == 0) {
            return a(height, width, rational);
        }
        if (height % 16 == 0) {
            return a(width, height, rational2);
        }
        return false;
    }

    private static int a(Size size) {
        return size.getWidth() * size.getHeight();
    }

    private static boolean a(int i2, int i3, Rational rational) {
        androidx.core.f.f.a(i3 % 16 == 0);
        double numerator = ((double) (i2 * rational.getNumerator())) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i3 + (-16))) && numerator < ((double) (i3 + 16));
    }

    private Map<Rational, List<Size>> c(List<Size> list) {
        HashMap map = new HashMap();
        map.put(f, new ArrayList());
        map.put(h, new ArrayList());
        for (Size size : list) {
            Rational rational = null;
            for (Rational rational2 : map.keySet()) {
                if (a(size, rational2)) {
                    List list2 = (List) map.get(rational2);
                    if (!list2.contains(size)) {
                        list2.add(size);
                    }
                    rational = rational2;
                }
            }
            if (rational == null) {
                map.put(new Rational(size.getWidth(), size.getHeight()), new ArrayList(Collections.singleton(size)));
            }
        }
        return map;
    }

    private void a(List<Size> list, Size size) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = -1;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Size size2 = list.get(i3);
            if (size2.getWidth() < size.getWidth() || size2.getHeight() < size.getHeight()) {
                break;
            }
            if (i2 >= 0) {
                arrayList.add(list.get(i2));
            }
            i2 = i3;
        }
        list.removeAll(arrayList);
    }

    private List<List<Size>> d(List<List<Size>> list) {
        Iterator<List<Size>> it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= it.next().size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / list.get(0).size();
        int i3 = size;
        for (int i4 = 0; i4 < list.size(); i4++) {
            List<Size> list2 = list.get(i4);
            for (int i5 = 0; i5 < size; i5++) {
                ((List) arrayList.get(i5)).add(list2.get((i5 % i3) / size2));
            }
            if (i4 < list.size() - 1) {
                i3 = size2;
                size2 /= list.get(i4 + 1).size();
            }
        }
        return arrayList;
    }

    private Size[] a(Size[] sizeArr, int i2) {
        List<Size> listF = f(i2);
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        arrayList.removeAll(listF);
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    private Size[] a(int i2, androidx.camera.a.a.af afVar) {
        Size[] sizeArr = null;
        List<Pair<Integer, Size[]>> listA = afVar.a((List<Pair<Integer, Size[]>>) null);
        if (listA != null) {
            Iterator<Pair<Integer, Size[]>> it = listA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair<Integer, Size[]> next = it.next();
                if (((Integer) next.first).intValue() == i2) {
                    sizeArr = (Size[]) next.second;
                    break;
                }
            }
        }
        if (sizeArr == null) {
            return sizeArr;
        }
        Size[] sizeArrA = a(sizeArr, i2);
        Arrays.sort(sizeArrA, new b(true));
        return sizeArrA;
    }

    private Size[] d(int i2) {
        Size[] sizeArr = this.v.get(Integer.valueOf(i2));
        if (sizeArr != null) {
            return sizeArr;
        }
        Size[] sizeArrE = e(i2);
        this.v.put(Integer.valueOf(i2), sizeArrE);
        return sizeArrE;
    }

    private Size[] e(int i2) {
        Size[] outputSizes;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.n.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
        }
        if (Build.VERSION.SDK_INT < 23 && i2 == 34) {
            outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
        } else {
            outputSizes = streamConfigurationMap.getOutputSizes(i2);
        }
        if (outputSizes == null) {
            throw new IllegalArgumentException("Can not get supported output size for the format: " + i2);
        }
        Size[] sizeArrA = a(outputSizes, i2);
        Arrays.sort(sizeArrA, new b(true));
        return sizeArrA;
    }

    Size a(int i2) {
        return (Size) Collections.max(Arrays.asList(d(i2)), new b());
    }

    List<ax> a() {
        ArrayList arrayList = new ArrayList();
        ax axVar = new ax();
        axVar.a(ay.a(ay.b.PRIV, ay.a.MAXIMUM));
        arrayList.add(axVar);
        ax axVar2 = new ax();
        axVar2.a(ay.a(ay.b.JPEG, ay.a.MAXIMUM));
        arrayList.add(axVar2);
        ax axVar3 = new ax();
        axVar3.a(ay.a(ay.b.YUV, ay.a.MAXIMUM));
        arrayList.add(axVar3);
        ax axVar4 = new ax();
        axVar4.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar4.a(ay.a(ay.b.JPEG, ay.a.MAXIMUM));
        arrayList.add(axVar4);
        ax axVar5 = new ax();
        axVar5.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar5.a(ay.a(ay.b.JPEG, ay.a.MAXIMUM));
        arrayList.add(axVar5);
        ax axVar6 = new ax();
        axVar6.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar6.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        arrayList.add(axVar6);
        ax axVar7 = new ax();
        axVar7.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar7.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        arrayList.add(axVar7);
        ax axVar8 = new ax();
        axVar8.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar8.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar8.a(ay.a(ay.b.JPEG, ay.a.MAXIMUM));
        arrayList.add(axVar8);
        return arrayList;
    }

    List<ax> b() {
        ArrayList arrayList = new ArrayList();
        ax axVar = new ax();
        axVar.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar.a(ay.a(ay.b.PRIV, ay.a.RECORD));
        arrayList.add(axVar);
        ax axVar2 = new ax();
        axVar2.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar2.a(ay.a(ay.b.YUV, ay.a.RECORD));
        arrayList.add(axVar2);
        ax axVar3 = new ax();
        axVar3.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar3.a(ay.a(ay.b.YUV, ay.a.RECORD));
        arrayList.add(axVar3);
        ax axVar4 = new ax();
        axVar4.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar4.a(ay.a(ay.b.PRIV, ay.a.RECORD));
        axVar4.a(ay.a(ay.b.JPEG, ay.a.RECORD));
        arrayList.add(axVar4);
        ax axVar5 = new ax();
        axVar5.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar5.a(ay.a(ay.b.YUV, ay.a.RECORD));
        axVar5.a(ay.a(ay.b.JPEG, ay.a.RECORD));
        arrayList.add(axVar5);
        ax axVar6 = new ax();
        axVar6.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar6.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar6.a(ay.a(ay.b.JPEG, ay.a.MAXIMUM));
        arrayList.add(axVar6);
        return arrayList;
    }

    List<ax> c() {
        ArrayList arrayList = new ArrayList();
        ax axVar = new ax();
        axVar.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar.a(ay.a(ay.b.PRIV, ay.a.MAXIMUM));
        arrayList.add(axVar);
        ax axVar2 = new ax();
        axVar2.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar2.a(ay.a(ay.b.YUV, ay.a.MAXIMUM));
        arrayList.add(axVar2);
        ax axVar3 = new ax();
        axVar3.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar3.a(ay.a(ay.b.YUV, ay.a.MAXIMUM));
        arrayList.add(axVar3);
        ax axVar4 = new ax();
        axVar4.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar4.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar4.a(ay.a(ay.b.JPEG, ay.a.MAXIMUM));
        arrayList.add(axVar4);
        ax axVar5 = new ax();
        axVar5.a(ay.a(ay.b.YUV, ay.a.ANALYSIS));
        axVar5.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar5.a(ay.a(ay.b.YUV, ay.a.MAXIMUM));
        arrayList.add(axVar5);
        ax axVar6 = new ax();
        axVar6.a(ay.a(ay.b.YUV, ay.a.ANALYSIS));
        axVar6.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar6.a(ay.a(ay.b.YUV, ay.a.MAXIMUM));
        arrayList.add(axVar6);
        return arrayList;
    }

    List<ax> d() {
        ArrayList arrayList = new ArrayList();
        ax axVar = new ax();
        axVar.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar);
        ax axVar2 = new ax();
        axVar2.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar2.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar2);
        ax axVar3 = new ax();
        axVar3.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar3.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar3);
        ax axVar4 = new ax();
        axVar4.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar4.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar4.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar4);
        ax axVar5 = new ax();
        axVar5.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar5.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar5.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar5);
        ax axVar6 = new ax();
        axVar6.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar6.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar6.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar6);
        ax axVar7 = new ax();
        axVar7.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar7.a(ay.a(ay.b.JPEG, ay.a.MAXIMUM));
        axVar7.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar7);
        ax axVar8 = new ax();
        axVar8.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar8.a(ay.a(ay.b.JPEG, ay.a.MAXIMUM));
        axVar8.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar8);
        return arrayList;
    }

    List<ax> e() {
        ArrayList arrayList = new ArrayList();
        ax axVar = new ax();
        axVar.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar.a(ay.a(ay.b.PRIV, ay.a.MAXIMUM));
        arrayList.add(axVar);
        ax axVar2 = new ax();
        axVar2.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar2.a(ay.a(ay.b.YUV, ay.a.MAXIMUM));
        arrayList.add(axVar2);
        ax axVar3 = new ax();
        axVar3.a(ay.a(ay.b.YUV, ay.a.PREVIEW));
        axVar3.a(ay.a(ay.b.YUV, ay.a.MAXIMUM));
        arrayList.add(axVar3);
        return arrayList;
    }

    List<ax> f() {
        ArrayList arrayList = new ArrayList();
        ax axVar = new ax();
        axVar.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar.a(ay.a(ay.b.PRIV, ay.a.ANALYSIS));
        axVar.a(ay.a(ay.b.YUV, ay.a.MAXIMUM));
        axVar.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar);
        ax axVar2 = new ax();
        axVar2.a(ay.a(ay.b.PRIV, ay.a.PREVIEW));
        axVar2.a(ay.a(ay.b.PRIV, ay.a.ANALYSIS));
        axVar2.a(ay.a(ay.b.JPEG, ay.a.MAXIMUM));
        axVar2.a(ay.a(ay.b.RAW, ay.a.MAXIMUM));
        arrayList.add(axVar2);
        return arrayList;
    }

    private void h() {
        this.j.addAll(a());
        int i2 = this.p;
        if (i2 == 0 || i2 == 1 || i2 == 3) {
            this.j.addAll(b());
        }
        int i3 = this.p;
        if (i3 == 1 || i3 == 3) {
            this.j.addAll(c());
        }
        int[] iArr = (int[]) this.n.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i4 : iArr) {
                if (i4 == 3) {
                    this.s = true;
                } else if (i4 == 6) {
                    this.t = true;
                }
            }
        }
        if (this.s) {
            this.j.addAll(d());
        }
        if (this.t && this.p == 0) {
            this.j.addAll(e());
        }
        if (this.p == 3) {
            this.j.addAll(f());
        }
    }

    private void b(WindowManager windowManager) {
        this.u = az.a(new Size(640, 480), a(windowManager), j());
    }

    public static Size a(WindowManager windowManager) {
        Size size;
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        if (point.x > point.y) {
            size = new Size(point.x, point.y);
        } else {
            size = new Size(point.y, point.x);
        }
        return (Size) Collections.min(Arrays.asList(new Size(size.getWidth(), size.getHeight()), f1475a), new b());
    }

    private Size j() {
        Size size = e;
        try {
            CamcorderProfile camcorderProfile = this.m.get(Integer.parseInt(this.l), 1);
            return camcorderProfile != null ? new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight) : size;
        } catch (NumberFormatException unused) {
            return k();
        }
    }

    private Size k() {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.n.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
        }
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return e;
        }
        Arrays.sort(outputSizes, new b(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = f1478d;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return e;
    }

    private List<Size> f(int i2) {
        List<Size> list = this.r.get(Integer.valueOf(i2));
        if (list != null) {
            return list;
        }
        List<Size> listA = this.o.a(i2);
        this.r.put(Integer.valueOf(i2), listA);
        return listA;
    }

    static final class b implements Comparator<Size> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1480a;

        b() {
            this.f1480a = false;
        }

        b(boolean z) {
            this.f1480a = false;
            this.f1480a = z;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Size size, Size size2) {
            int iSignum = Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            return this.f1480a ? iSignum * (-1) : iSignum;
        }
    }

    static final class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rational f1479a;

        a(Rational rational) {
            this.f1479a = rational;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            return (int) Math.signum(Float.valueOf(Math.abs(rational.floatValue() - this.f1479a.floatValue())).floatValue() - Float.valueOf(Math.abs(rational2.floatValue() - this.f1479a.floatValue())).floatValue());
        }
    }
}
