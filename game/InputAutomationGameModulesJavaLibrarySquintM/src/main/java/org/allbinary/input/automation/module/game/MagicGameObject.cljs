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
;; package org.allbinary.input.automation.module.game

(ns MagicGameObject (:require-macros [JR]))

(JR/register 'MagicGameObject 'MeteredGameObject '[MagicGameObjectInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MP_LABEL nil)
    (JR/fset this :MP_LABEL "MP:")
  this)

    
(defn jinit_4 [this p_bufferedImage p_minX p_maxX p_y]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_minX (volatile! p_minX) l_maxX (volatile! p_maxX) l_y (volatile! p_y)]
        (MeteredGameObject/jinit_4 this @l_bufferedImage @l_minX @l_maxX @l_y) (jinitfields this))
  this)

(defn jnew_4 [p_bufferedImage p_minX p_maxX p_y ]
  (let [o (JR/alloc 'MagicGameObject)] (jinit_4 o p_bufferedImage p_minX p_maxX p_y) o))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :MP_LABEL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke-super 'MeteredGameObject this :jm_toString_0))
        (JR/to-string-of @l_stringBuffer)))



