package com.tugalsan.dsk.webcam;

import module java.desktop;
import module com.tugalsan.api.opencv;
import module org.bytedeco.javacv;
import java.io.File;

public class Main implements Runnable {

    public static void main(String... args) {
        var gs = new Main();
        var th = new Thread(gs);
        th.start();
    }

    public Main() {
        canvas.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    CanvasFrame canvas = TS_OpenCVFrameUtils.newCanvasFrame(Main.class.getSimpleName());

    @Override
    public void run() {
        try {
            new File("images").mkdir();
            var grabber = TS_OpenCVFrameUtils.newFrameGrabber_getFirst();
            grabber.start();
            var converter = TS_OpenCVFrameUtils.newFrameConverter();

            while (true) {
                run_do(grabber, converter);
                Thread.sleep(INTERVAL);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    final int INTERVAL = 100;

    private void run_do(OpenCVFrameGrabber grabber, OpenCVFrameConverter.ToIplImage converter) throws FrameGrabber.Exception {
        var filename = "images" + File.separator + (i++) + "-aa.jpg";
        var frame = grabber.grab();
        var img = converter.convert(frame);
        TS_OpenCVImageUtils.flip_anti_clockwise(img);
        TS_OpenCVImageUtils.saveImage(img, filename);
        canvas.showImage(converter.convert(img));
    }
    int i = 0;

}
