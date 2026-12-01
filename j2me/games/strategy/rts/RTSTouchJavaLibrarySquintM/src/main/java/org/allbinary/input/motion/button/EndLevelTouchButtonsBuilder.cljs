;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2007 AllBinary 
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
;; package org.allbinary.input.motion.button

(ns EndLevelTouchButtonsBuilder (:require-macros [JR]))

(JR/register 'EndLevelTouchButtonsBuilder 'TouchButtonsListBuilder '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (TouchButtonsListBuilder/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'EndLevelTouchButtonsBuilder)] (jinit_0 o) o))

    
(defn jm_getList_0 [this]
  (let [ l_list (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (vreset! l_list (BasicArrayListD/jnew_0))
            (JR/invoke @l_list :jm_addAllList_1 (JR/invoke (BasicTouchButtonsBuilder/jnew_0) :jm_getList_0))
            (JR/invoke @l_list :jm_addAllList_1 (JR/invoke (BuildingScrollTouchButtonsBuilder/jnew_0) :jm_getList_0))
            (JR/invoke @l_list :jm_addAllList_1 (JR/invoke (UpgradeDowngradeTouchButtonsBuilder/jnew_0) :jm_getList_0))
            (JR/invoke this :jm_addList_1 @l_list)
            (JR/jreturn @l_list))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)
            (JR/jreturn (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0))) :else (throw jt))))))))



