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
;; package org.allbinary.gui.swing.workers

(ns JListSwingWorker (:require-macros [JR]))

(JR/register 'JListSwingWorker 'javax.swing.SwingWorker '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :jList nil)
  (JR/fdefault this :listModel nil)
  this)

    
(defn jinit_2 [this p_jList p_listModel]
  (let [ l_jList (volatile! p_jList) l_listModel (volatile! p_listModel)]
    (JR/jsuper-init this 'javax.swing.SwingWorker []) (jinitfields this)
        (JR/invoke this :jm_setJList_1 @l_jList)
        (JR/invoke this :jm_setListModel_1 @l_listModel))
  this)

(defn jnew_2 [p_jList p_listModel ]
  (let [o (JR/alloc 'JListSwingWorker)] (jinit_2 o p_jList p_listModel) o))

    
(defn jm_doInBackground_0 [this]
  (let []
        nil))

    
(defn jm_done_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getJList_0) :jm_setModel_1 (JR/invoke this :jm_getListModel_0))))

    
(defn jm_getJList_0 [this]
  (let []
        (JR/fget this :jList)))

    
(defn jm_setJList_1 [this p_jList]
  (let [ l_jList (volatile! p_jList)]
        (JR/fset this :jList @l_jList)))
(JR/signature 'JListSwingWorker :jm_setJList_1 "Ljavax/swing/JList;" 'jm_setJList_1)

    
(defn jm_getListModel_0 [this]
  (let []
        (JR/fget this :listModel)))

    
(defn jm_setListModel_1 [this p_listModel]
  (let [ l_listModel (volatile! p_listModel)]
        (JR/fset this :listModel @l_listModel)))
(JR/signature 'JListSwingWorker :jm_setListModel_1 "Ljavax/swing/ListModel;" 'jm_setListModel_1)



