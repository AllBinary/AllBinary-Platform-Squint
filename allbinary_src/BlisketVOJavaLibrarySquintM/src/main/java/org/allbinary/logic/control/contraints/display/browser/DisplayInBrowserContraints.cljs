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
;; package org.allbinary.logic.control.contraints.display.browser

(ns DisplayInBrowserContraints (:require-macros [JR]))

(JR/register 'DisplayInBrowserContraints nil '[DisplayInBrowserContraintsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :frameable false)
  (JR/fdefault this :mountable false)
  (JR/fdefault this :quickFrameable false)
  (JR/fdefault this :mountedLink nil)
  this)

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node)]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'DisplayInBrowserContraints)] (jinit_1 o p_node) o))

    
(defn jm_isMountable_0 [this]
  (let []
        (JR/fget this :mountable)))

    
(defn jm_setMountable_1 [this p_mountable]
  (let [ l_mountable (volatile! p_mountable)]
        (JR/fset this :mountable @l_mountable)))
(JR/signature 'DisplayInBrowserContraints :jm_setMountable_1 "Z" 'jm_setMountable_1)

    
(defn jm_isFrameable_0 [this]
  (let []
        (JR/fget this :frameable)))

    
(defn jm_setFrameable_1 [this p_frameable]
  (let [ l_frameable (volatile! p_frameable)]
        (JR/fset this :frameable @l_frameable)))
(JR/signature 'DisplayInBrowserContraints :jm_setFrameable_1 "Z" 'jm_setFrameable_1)

    
(defn jm_isQuickFrameable_0 [this]
  (let []
        (JR/fget this :quickFrameable)))

    
(defn jm_setQuickFrameable_1 [this p_quickFrameable]
  (let [ l_quickFrameable (volatile! p_quickFrameable)]
        (JR/fset this :quickFrameable @l_quickFrameable)))
(JR/signature 'DisplayInBrowserContraints :jm_setQuickFrameable_1 "Z" 'jm_setQuickFrameable_1)

    
(defn jm_getMountedLink_0 [this]
  (let []
        (JR/fget this :mountedLink)))

    
(defn jm_setMountedLink_1 [this p_mountedLink]
  (let [ l_mountedLink (volatile! p_mountedLink)]
        (JR/fset this :mountedLink @l_mountedLink)))
(JR/signature 'DisplayInBrowserContraints :jm_setMountedLink_1 "Ljava/lang/String;" 'jm_setMountedLink_1)



