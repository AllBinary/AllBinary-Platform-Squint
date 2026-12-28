;; Generated Code Do Not Modify
;; package org.allbinary.graphics.form.item

(ns ABTextItem (:require-macros [JR]))

(JR/register 'ABTextItem 'CustomCustomItem '[ABCustomItemInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_5 [this p_label p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor]
  (let [ l_label p_label l_layout p_layout l_altText p_altText l_backgroundBasicColor p_backgroundBasicColor l_foregroundBasicColor p_foregroundBasicColor]
        (CustomCustomItem/jinit_3 this l_label l_backgroundBasicColor l_foregroundBasicColor) (jinitfields this))
  this)

(defn jnew_5 [p_label p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor ]
  (let [o (JR/alloc 'ABTextItem)] (jinit_5 o p_label p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor) o))

    
(defn jm_keyPressed_1 [this p_keyCode]
  (let [ l_keyCode p_keyCode]
        nil))
(JR/signature 'ABTextItem :jm_keyPressed_1 "I" 'jm_keyPressed_1)

    
(defn jm_paintUnselected_3 [this p_graphics p_x p_y]
  (let [ l_graphics p_graphics l_x p_x l_y p_y]
        nil))
(JR/signature 'ABTextItem :jm_paintUnselected_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintUnselected_3)

    
(defn jm_getLabelStringComponent_0 [this]
  (let []
        (JR/sget 'ABStringComponent "NULL_STRING_COMPONENT")))

    
(defn jm_getMinimumWidth_0 [this]
  (let []
        (JR/invoke-super 'CustomCustomItem this :jm_getMinimumWidth_0)))

    
(defn jm_getMinimumHeight_0 [this]
  (let []
        (JR/invoke-super 'CustomCustomItem this :jm_getMinimumHeight_0)))

    
(defn jm_getLabel_0 [this]
  (let []
        (JR/invoke-super 'CustomCustomItem this :jm_getLabel_0)))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics p_graphics l_x p_x l_y p_y]
        (JR/invoke-super 'CustomCustomItem this :jm_paintXY_3 l_graphics l_x l_y)))
(JR/signature 'ABTextItem :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)



