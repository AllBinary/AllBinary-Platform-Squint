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
;; package org.allbinary.image.gui

(ns ImageJPanel (:require-macros [JR]))

(JR/register 'ImageJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :canvasStrings nil)
  (JR/fdefault this :isDrawn false)
  (JR/fdefault this :bufferedImage nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :canvasStrings (JR/scall 'CanvasStrings :jm_getInstance_0))
    (JR/fset this :isDrawn false)
  this)

    
(defn jinit_1 [this p_bufferedImage]
  (let [ l_bufferedImage (volatile! p_bufferedImage)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/fset this :bufferedImage @l_bufferedImage)
        (JR/invoke this :jm_setSize_2 (JR/invoke (JR/fget this :bufferedImage) :jm_getWidth_1 nil) (JR/invoke (JR/fget this :bufferedImage) :jm_getHeight_1 nil)))
  this)

(defn jnew_1 [p_bufferedImage ]
  (let [o (JR/alloc 'ImageJPanel)] (jinit_1 o p_bufferedImage) o))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (if (not (JR/fget this :isDrawn))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :canvasStrings) :PAINT))
            (JR/invoke @l_graphics :jm_drawImage_6 (JR/fget this :bufferedImage) 0 0 (JR/invoke (JR/fget this :bufferedImage) :jm_getWidth_1 nil) (JR/invoke (JR/fget this :bufferedImage) :jm_getHeight_1 nil) nil)
            (JR/fset this :isDrawn true)))))
(JR/signature 'ImageJPanel :jm_paint_1 "Ljava/awt/Graphics;" 'jm_paint_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_layout (volatile! nil)]
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 400 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 300 java.lang.Short/MAX_VALUE))))



