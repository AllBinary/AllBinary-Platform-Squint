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

(ns HitPointGameObject (:require-macros [JR]))

(JR/register 'HitPointGameObject 'MeteredGameObject '[HitPointGameObjectInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :damaged false)
  (JR/fdefault this :closeDeath false)
  (JR/fdefault this :HP_LABEL nil)
  (JR/fdefault this :IS_DAMAGED_LABEL nil)
  (JR/fdefault this :IS_CLOSE_DEATH_LABEL nil)
    (JR/fset this :damaged false)
    (JR/fset this :closeDeath false)
    (JR/fset this :HP_LABEL "HP: ")
    (JR/fset this :IS_DAMAGED_LABEL "isDamaged: ")
    (JR/fset this :IS_CLOSE_DEATH_LABEL "isCloseDeath: ")
  this)

    
(defn jinit_4 [this p_bufferedImage p_minX p_maxX p_y]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_minX (volatile! p_minX) l_maxX (volatile! p_maxX) l_y (volatile! p_y)]
        (MeteredGameObject/jinit_4 this @l_bufferedImage @l_minX @l_maxX @l_y) (jinitfields this)
        (if (< (JR/invoke (JR/aget* (JR/invoke this :jm_getRatios_0) (int (JR/unchecked-subtract (JR/alen @l_bufferedImage) 1))) :jm_doubleValue_0) (double (JR/c2i 1.0)))
            (do
            (JR/invoke this :jm_setDamaged_1 true))
            (do
            (JR/invoke this :jm_setDamaged_1 false)))
        (if (> (JR/invoke (JR/aget* (JR/invoke this :jm_getRatios_0) (int (JR/unchecked-subtract (JR/alen @l_bufferedImage) 1))) :jm_doubleValue_0) (double (JR/c2i 0.25)))
            (do
            (JR/fset this :closeDeath false))
            (do
            (JR/fset this :closeDeath true))))
  this)

(defn jnew_4 [p_bufferedImage p_minX p_maxX p_y ]
  (let [o (JR/alloc 'HitPointGameObject)] (jinit_4 o p_bufferedImage p_minX p_maxX p_y) o))

    
(defn jm_isMoreThan_1 [this p_aFloat]
  (let [ l_aFloat (volatile! p_aFloat)]
        (if (> (JR/invoke (JR/aget* (JR/invoke this :jm_getRatios_0) (int (JR/unchecked-subtract (JR/alen (JR/invoke this :jm_getRatios_0)) 1))) :jm_doubleValue_0) (double (JR/c2i @l_aFloat)))
            (do
            true)
            (do
            false))))
(JR/signature 'HitPointGameObject :jm_isMoreThan_1 "F" 'jm_isMoreThan_1)

    
(defn jm_isCloseDeath_0 [this]
  (let []
        (JR/fget this :closeDeath)))

    
(defn jm_setCloseDeath_1 [this p_closeDeath]
  (let [ l_closeDeath (volatile! p_closeDeath)]
        (JR/fset this :closeDeath @l_closeDeath)))
(JR/signature 'HitPointGameObject :jm_setCloseDeath_1 "Z" 'jm_setCloseDeath_1)

    
(defn jm_isDamaged_0 [this]
  (let []
        (JR/fget this :damaged)))

    
(defn jm_setDamaged_1 [this p_damaged]
  (let [ l_damaged (volatile! p_damaged)]
        (JR/fset this :damaged @l_damaged)))
(JR/signature 'HitPointGameObject :jm_setDamaged_1 "Z" 'jm_setDamaged_1)

    
(defn jm_toString_0 [this]
  (let [ l_commonSeps (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :HP_LABEL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke-super 'MeteredGameObject this :jm_toString_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :IS_DAMAGED_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isDamaged_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :IS_CLOSE_DEATH_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isCloseDeath_0))
        (JR/to-string-of @l_stringBuffer)))



