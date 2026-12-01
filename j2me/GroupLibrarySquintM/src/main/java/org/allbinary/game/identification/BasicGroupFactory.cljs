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
;; package org.allbinary.game.identification

(ns BasicGroupFactory (:require-macros [JR]))

(JR/register 'BasicGroupFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :NO_SUCH_GROUP nil)
  (JR/fdefault this :GOOD nil)
  (JR/fdefault this :ENEMY nil)
  (JR/fdefault this :ENEMY_ON_LEVEL nil)
  (JR/fdefault this :NONE nil)
  (JR/fdefault this :GOOD_ARRAY nil)
  (JR/fdefault this :ENEMY_ARRAY nil)
  (JR/fdefault this :ENEMY_ON_LEVEL_ARRAY nil)
  (JR/fdefault this :NONE_ARRAY nil)
    (JR/fset this :NAME "GROUP_NAME")
    (JR/fset this :NO_SUCH_GROUP "No Such Group: ")
    (JR/fset this :GOOD (Group/jnew_2 "Good Guys" (JR/i16 0)))
    (JR/fset this :ENEMY (Group/jnew_2 "Bad Guys" (JR/i16 1)))
    (JR/fset this :ENEMY_ON_LEVEL (Group/jnew_2 "Bad Guys on Level" (JR/i16 2)))
    (JR/fset this :NONE (Group/jnew_2 "Not On A Team" (JR/i16 3)))
    (JR/fset this :GOOD_ARRAY (JR/afrom "Object" 1 [(JR/fget this :GOOD)]))
    (JR/fset this :ENEMY_ARRAY (JR/afrom "Object" 1 [(JR/fget this :ENEMY)]))
    (JR/fset this :ENEMY_ON_LEVEL_ARRAY (JR/afrom "Object" 1 [(JR/fget this :ENEMY) (JR/fget this :ENEMY_ON_LEVEL)]))
    (JR/fset this :NONE_ARRAY (JR/afrom "Object" 1 [(JR/fget this :NONE)]))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BasicGroupFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (BasicGroupFactory/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (BasicGroupFactory/jstatic_set_instance (BasicGroupFactory/jnew_0))))
        (BasicGroupFactory/jstatic_instance)))



