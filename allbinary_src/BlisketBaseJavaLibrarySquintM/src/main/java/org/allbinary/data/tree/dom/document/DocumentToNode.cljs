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
;; package org.allbinary.data.tree.dom.document

(ns DocumentToNode (:require-macros [JR]))

(JR/register 'DocumentToNode nil '[])

(def jsv_XMLROOT (atom nil))
(def jsv_XMLROOTSTART (atom nil))
(def jsv_XMLROOTEND (atom nil))
(def jsv_XMLJSPROOTSTART (atom nil))
(def jsv_XMLEND (atom nil))
(def jsv_XMLJSPROOTENDSTART (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_XMLROOT [] (JR/ensure-init jclinit-state jclinit) @jsv_XMLROOT)
(defn jstatic_set_XMLROOT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_XMLROOT v))
(defn jstatic_XMLROOTSTART [] (JR/ensure-init jclinit-state jclinit) @jsv_XMLROOTSTART)
(defn jstatic_set_XMLROOTSTART [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_XMLROOTSTART v))
(defn jstatic_XMLROOTEND [] (JR/ensure-init jclinit-state jclinit) @jsv_XMLROOTEND)
(defn jstatic_set_XMLROOTEND [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_XMLROOTEND v))
(defn jstatic_XMLJSPROOTSTART [] (JR/ensure-init jclinit-state jclinit) @jsv_XMLJSPROOTSTART)
(defn jstatic_set_XMLJSPROOTSTART [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_XMLJSPROOTSTART v))
(defn jstatic_XMLEND [] (JR/ensure-init jclinit-state jclinit) @jsv_XMLEND)
(defn jstatic_set_XMLEND [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_XMLEND v))
(defn jstatic_XMLJSPROOTENDSTART [] (JR/ensure-init jclinit-state jclinit) @jsv_XMLJSPROOTENDSTART)
(defn jstatic_set_XMLJSPROOTENDSTART [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_XMLJSPROOTENDSTART v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_XMLROOT "<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
    (reset! jsv_XMLROOTSTART "<?xml")
    (reset! jsv_XMLROOTEND "?>")
    (reset! jsv_XMLJSPROOTSTART "<jsp:root")
    (reset! jsv_XMLEND ">")
    (reset! jsv_XMLJSPROOTENDSTART "</jsp:root")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DocumentToNode)] (jinit_0 o) o))

    
(defn jm_convertDocumentToNodeString_1 [p_documentString]
  (let [this nil l_documentString (volatile! p_documentString) l_replaceXmlRoot (volatile! nil)]
        (vreset! l_documentString (DocumentToNode/jm_remove_3 @l_documentString (DocumentToNode/jstatic_XMLJSPROOTSTART) (DocumentToNode/jstatic_XMLEND)))
        (vreset! l_documentString (DocumentToNode/jm_remove_3 @l_documentString (DocumentToNode/jstatic_XMLJSPROOTENDSTART) (DocumentToNode/jstatic_XMLEND)))
        (vreset! l_replaceXmlRoot (Replace/jnew_2 (DocumentToNode/jstatic_XMLROOT) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/invoke @l_replaceXmlRoot :jm_all_1 @l_documentString)))

    
(defn jm_removeXmlDefinitionFromDocumentString_1 [p_documentString]
  (let [this nil l_documentString (volatile! p_documentString)]
        (DocumentToNode/jm_remove_3 @l_documentString (DocumentToNode/jstatic_XMLROOTSTART) (DocumentToNode/jstatic_XMLROOTEND))))

    
(defn jm_remove_3 [p_documentString p_start p_end]
  (let [this nil l_documentString (volatile! p_documentString) l_start (volatile! p_start) l_end (volatile! p_end) l_startIndex (volatile! nil) l_endIndex (volatile! nil) l_startString (volatile! nil) l_resultString (volatile! nil)](JR/method
        (vreset! l_startIndex 0)
        (JR/jwhile false false (not (JR/eq (vreset! l_startIndex (JR/invoke @l_documentString :jm_indexOf_1 @l_start)) (int (JR/unchecked-negate (JR/c2i 1)))))
            (if (>= @l_startIndex 0)
                (do
                (vreset! l_endIndex (JR/invoke @l_documentString :jm_indexOf_2 @l_end @l_startIndex))
                (if (>= @l_endIndex 0)
                    (do
                    (vreset! l_startString (JR/invoke @l_documentString :jm_substring_2 0 @l_startIndex))
                    (vreset! l_resultString (JR/invoke @l_documentString :jm_substring_1 (int (JR/unchecked-add @l_endIndex 1))))
                    (JR/jreturn (str (JR/s @l_startString) (JR/s @l_resultString))))))))
        @l_documentString)))



