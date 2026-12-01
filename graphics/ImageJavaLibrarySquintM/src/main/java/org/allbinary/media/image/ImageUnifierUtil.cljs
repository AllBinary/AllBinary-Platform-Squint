;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.media.image

(ns ImageUnifierUtil (:require-macros [JR]))

(JR/register 'ImageUnifierUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageUnifierUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :imageUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageUnifierUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageUnifierUtil)] (jinit_0 o) o))

    
(defn jm_getDefaultConfiguration_0 [this]
  (let [ l_ge (volatile! nil) l_gd (volatile! nil)]
        (vreset! l_ge (java.awt.GraphicsEnvironment/getLocalGraphicsEnvironment))
        (vreset! l_gd (JR/invoke @l_ge :jm_getDefaultScreenDevice_0))
        (JR/invoke @l_gd :jm_getDefaultConfiguration_0)))

    
(defn jm_getImage_2 [this p_bufferedImageArray p_imageUnifierProperties]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_imageUnifierProperties (volatile! p_imageUnifierProperties) l_newBufferedImage (volatile! nil) l_commonLabels (volatile! nil) l_g (volatile! nil) l_columnIndex (volatile! nil) l_rowIndex (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_totalColumnsMinusOne (volatile! nil) l_index (volatile! nil)]
        (vreset! l_newBufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_create_2 (JR/invoke @l_imageUnifierProperties :jm_getWidth_0) (JR/invoke @l_imageUnifierProperties :jm_getHeight_0)))
        (vreset! l_commonLabels (JR/scall 'CommonLabels :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Setting Image - ") (JR/s (JR/fget @l_commonLabels :WIDTH_LABEL)))) (JR/s (JR/invoke @l_newBufferedImage :jm_getWidth_0)))) (JR/s (JR/fget @l_commonLabels :HEIGHT_LABEL)))) (JR/s (JR/invoke @l_newBufferedImage :jm_getHeight_0))) this "getImage")
        (vreset! l_g (JR/invoke @l_newBufferedImage :jm_createGraphics_0))
        (vreset! l_columnIndex 0)
        (vreset! l_rowIndex 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageArray)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_x (JR/imul (JR/invoke (JR/invoke (JR/invoke @l_imageUnifierProperties :jm_getImageUnifierCell_0) :jm_getWidth_0) :jm_intValue_0) (JR/vinc l_columnIndex 1 :int true)))
            (vreset! l_y (JR/imul (JR/invoke (JR/invoke (JR/invoke @l_imageUnifierProperties :jm_getImageUnifierCell_0) :jm_getHeight_0) :jm_intValue_0) @l_rowIndex))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Adding Image: ") (JR/s @l_index))) (JR/s " x: "))) (JR/s @l_x))) (JR/s " y: "))) (JR/s @l_y)) this "getImage")
            (JR/invoke @l_g :jm_drawImage_6 (JR/aget* @l_bufferedImageArray @l_index) @l_x @l_y (JR/invoke (JR/invoke (JR/invoke @l_imageUnifierProperties :jm_getImageUnifierCell_0) :jm_getWidth_0) :jm_intValue_0) (JR/invoke (JR/invoke (JR/invoke @l_imageUnifierProperties :jm_getImageUnifierCell_0) :jm_getHeight_0) :jm_intValue_0) nil)
            (vreset! l_totalColumnsMinusOne (int (JR/unchecked-subtract (JR/invoke (JR/invoke @l_imageUnifierProperties :jm_getColumns_0) :jm_intValue_0) 1)))
            (if (> @l_columnIndex @l_totalColumnsMinusOne)
                (do
                (JR/vinc l_rowIndex 1 :int false)
                (vreset! l_columnIndex 0)))))
        (JR/invoke @l_g :jm_dispose_0)
        @l_newBufferedImage))
(JR/signature 'ImageUnifierUtil :jm_getImage_2 "[Ljava/awt/image/BufferedImage;Lorg/allbinary/media/image/ImageUnifierProperties;" 'jm_getImage_2)



