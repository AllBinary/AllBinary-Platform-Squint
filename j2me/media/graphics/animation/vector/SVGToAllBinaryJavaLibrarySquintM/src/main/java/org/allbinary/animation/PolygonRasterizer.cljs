;; Generated Code Do Not Modify
;; package org.allbinary.animation

(ns PolygonRasterizer (:require-macros [JR]))

(JR/register 'PolygonRasterizer nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PolygonRasterizer/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PolygonRasterizer)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PolygonRasterizer/jstatic_instance)))

    
(defn jm_getPixelBuffer_6 [this p_svgPath p_pathX p_pathY p_pixelBuffer p_width p_height]
  (let [ l_svgPath (volatile! p_svgPath) l_pathX (volatile! p_pathX) l_pathY (volatile! p_pathY) l_pixelBuffer (volatile! p_pixelBuffer) l_width (volatile! p_width) l_height (volatile! p_height) l_pointCount (volatile! nil) l_i (volatile! nil)]
        (vreset! l_pointCount (JR/scall 'PathParser :jm_parsePath_4 @l_svgPath @l_pathX @l_pathY (JR/alen @l_pathX)))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i (JR/alen @l_pixelBuffer)) (do (JR/vinc l_i 1 :int false))
            (JR/aset* @l_pixelBuffer @l_i (int 0xFFFFFFFF))))
        (JR/invoke (PolygonRasterizer/jm_getInstance_0) :jm_fillPolygon_7 @l_pathX @l_pathY @l_pointCount @l_pixelBuffer @l_width @l_height (int 0xFFFF00FF))
        @l_pixelBuffer))
(JR/signature 'PolygonRasterizer :jm_getPixelBuffer_6 "Ljava/lang/String;[I[I[III" 'jm_getPixelBuffer_6)

    
(defn jm_fillPolygon_7 [this p_polyX p_polyY p_numPoints p_buffer p_width p_height p_colorRGB]
  (let [ l_polyX (volatile! p_polyX) l_polyY (volatile! p_polyY) l_numPoints (volatile! p_numPoints) l_buffer (volatile! p_buffer) l_width (volatile! p_width) l_height (volatile! p_height) l_colorRGB (volatile! p_colorRGB) l_fixedPoint (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_minY (volatile! nil) l_maxY (volatile! nil) l_i (volatile! nil) l_scanlineX (volatile! nil) l_intersectCount (volatile! nil) l_next (volatile! nil) l_x1 (volatile! nil) l_y1 (volatile! nil) l_x2 (volatile! nil) l_y2 (volatile! nil) l_interX (volatile! nil) l_temp (volatile! nil) l_j (volatile! nil) l_startX (volatile! nil) l_endX (volatile! nil) l_rowOffset (volatile! nil) l_pixelX (volatile! nil) l_scanY (volatile! nil)](JR/method
        (if (< @l_numPoints 3)
            (do
            (JR/jreturn)))
        (vreset! l_fixedPoint (JR/scall 'FixedPoint :jm_getInstance_0))
        (vreset! l_x (JR/anew "INT" 1 @l_numPoints))
        (vreset! l_y (JR/anew "INT" 1 @l_numPoints))
        (vreset! l_minY @l_height)
        (vreset! l_maxY 0)
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_numPoints) (do (JR/vinc l_i 1 :int false))
            (JR/aset* @l_x @l_i (JR/invoke @l_fixedPoint :jm_toInt_1 (JR/aget* @l_polyX @l_i)))
            (JR/aset* @l_y @l_i (JR/invoke @l_fixedPoint :jm_toInt_1 (JR/aget* @l_polyY @l_i)))
            (if (< (JR/aget* @l_y @l_i) @l_minY)
                (do
                (vreset! l_minY (JR/aget* @l_y @l_i))))
            (if (> (JR/aget* @l_y @l_i) @l_maxY)
                (do
                (vreset! l_maxY (JR/aget* @l_y @l_i))))))
        (if (< @l_minY 0)
            (do
            (vreset! l_minY 0)))
        (if (>= @l_maxY @l_height)
            (do
            (vreset! l_maxY (int (JR/unchecked-subtract @l_height 1)))))
        (vreset! l_scanlineX (JR/anew "INT" 1 @l_numPoints))
        (do (vreset! l_scanY @l_minY)
            (JR/jfor false false (<= @l_scanY @l_maxY) (do (JR/vinc l_scanY 1 :int false))
            (vreset! l_intersectCount 0)
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_numPoints) (do (JR/vinc l_i 1 :int false))
                (vreset! l_next (rem (int (JR/unchecked-add @l_i 1)) @l_numPoints))
                (vreset! l_x1 (JR/aget* @l_x @l_i))
                (vreset! l_y1 (JR/aget* @l_y @l_i))
                (vreset! l_x2 (JR/aget* @l_x @l_next))
                (vreset! l_y2 (JR/aget* @l_y @l_next))
                (if (or (and (< @l_y1 @l_scanY) (>= @l_y2 @l_scanY)) (and (< @l_y2 @l_scanY) (>= @l_y1 @l_scanY)))
                    (do
                    (if (not (== @l_y2 @l_y1))
                        (do
                        (vreset! l_interX (int (JR/unchecked-add @l_x1 (JR/idiv (JR/imul (int (JR/unchecked-subtract @l_scanY @l_y1)) (int (JR/unchecked-subtract @l_x2 @l_x1))) (int (JR/unchecked-subtract @l_y2 @l_y1))))))
                        (JR/aset* @l_scanlineX (JR/vinc l_intersectCount 1 :int true) @l_interX)))))))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i (int (JR/unchecked-subtract @l_intersectCount 1))) (do (JR/vinc l_i 1 :int false))
                (do (vreset! l_j (int (JR/unchecked-add @l_i 1)))
                    (JR/jfor false false (< @l_j @l_intersectCount) (do (JR/vinc l_j 1 :int false))
                    (if (> (JR/aget* @l_scanlineX @l_i) (JR/aget* @l_scanlineX @l_j))
                        (do
                        (vreset! l_temp (JR/aget* @l_scanlineX @l_i))
                        (JR/aset* @l_scanlineX @l_i (JR/aget* @l_scanlineX @l_j))
                        (JR/aset* @l_scanlineX @l_j @l_temp)))))))
            (do (vreset! l_i 0)
                (JR/jfor true false (< @l_i @l_intersectCount) (do (vreset! l_i (int (JR/unchecked-add @l_i 2))))
                (if (>= (int (JR/unchecked-add @l_i 1)) @l_intersectCount)
                    (do
                    (JR/jbreak)))
                (vreset! l_startX (JR/aget* @l_scanlineX @l_i))
                (vreset! l_endX (JR/aget* @l_scanlineX (int (JR/unchecked-add @l_i 1))))
                (if (< @l_startX 0)
                    (do
                    (vreset! l_startX 0)))
                (if (>= @l_endX @l_width)
                    (do
                    (vreset! l_endX (int (JR/unchecked-subtract @l_width 1)))))
                (vreset! l_rowOffset (JR/imul @l_scanY @l_width))
                (do (vreset! l_pixelX @l_startX)
                    (JR/jfor false false (<= @l_pixelX @l_endX) (do (JR/vinc l_pixelX 1 :int false))
                    (JR/aset* @l_buffer (int (JR/unchecked-add @l_rowOffset @l_pixelX)) @l_colorRGB))))))))))
(JR/signature 'PolygonRasterizer :jm_fillPolygon_7 "[I[II[IIII" 'jm_fillPolygon_7)

    
(defn jm_main_1 [this p_args]
  (let [ l_args (volatile! p_args) l_width (volatile! nil) l_height (volatile! nil) l_pathX (volatile! nil) l_pathY (volatile! nil) l_pixelBuffer (volatile! nil) l_svgPath (volatile! nil)]
        (vreset! l_width 100)
        (vreset! l_height 100)
        (vreset! l_pathX (JR/anew "INT" 1 200))
        (vreset! l_pathY (JR/anew "INT" 1 200))
        (vreset! l_pixelBuffer (JR/anew "INT" 1 (JR/imul @l_width @l_height)))
        (vreset! l_svgPath "M 32.139812,81.554575 14.450128,74.294372 V 50.000034 25.705697 l 17.73231,-7.268329 C 41.935209,14.439788 49.953112,11.168898 50,11.168723 c 0.04689,-1.74e-4 8.064791,3.270238 17.817562,7.267583 l 17.73231,7.267899 V 50 74.295795 l -17.73231,7.2679 c -9.752771,3.997344 -17.789855,7.264116 -17.860188,7.259492 -0.07033,-0.0046 -8.088235,-3.275499 -17.817562,-7.268612 z")
        (JR/invoke (PolygonRasterizer/jm_getInstance_0) :jm_getPixelBuffer_6 @l_svgPath @l_pathX @l_pathY @l_pixelBuffer @l_width @l_height)))
(JR/signature 'PolygonRasterizer :jm_main_1 "[Ljava/lang/String;" 'jm_main_1)



