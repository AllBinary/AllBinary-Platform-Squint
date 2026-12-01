;;
;; AllBinary Open License Version 1
;; Copyright (c) 2022 AllBinary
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
;; package org.allbinary.data.tree.dom

(ns AbXslHelper (:require-macros [JR]))

(JR/register 'AbXslHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AbXslHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AbXslHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbXslHelper/jstatic_instance)))

    
(defn jm_translate_2_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_file_AbFile_ [this p_xslFile p_xmlFile]
  (let [ l_xslFile (volatile! p_xslFile) l_xmlFile (volatile! p_xmlFile)]
        (JR/invoke this :jm_translate_2 (JR/invoke @l_xslFile :jm_getAbsolutePath_0) (JR/invoke @l_xmlFile :jm_getAbsolutePath_0))))
(JR/signature 'AbXslHelper :jm_translate_2 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/file/AbFile;" 'jm_translate_2_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_file_AbFile_)

(declare jm_translate_2_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_file_AbFile_ jm_translate_2_oLorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_ jm_translate_2_oLjava_lang_String_Ljava_lang_String_)
(defn jm_translate_2 [& jargs]
  (JR/overload "jm_translate_2" [["Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/file/AbFile;" jm_translate_2_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_file_AbFile_]["Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;" jm_translate_2_oLorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_]["Ljava/lang/String;Ljava/lang/String;" jm_translate_2_oLjava_lang_String_Ljava_lang_String_]] (rest jargs) jargs))

    
(defn jm_translate_2_oLorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_ [this p_xslPath p_xmlPath]
  (let [ l_xslPath (volatile! p_xslPath) l_xmlPath (volatile! p_xmlPath)]
        (JR/invoke this :jm_translate_2 (JR/invoke @l_xslPath :jm_getPath_0) (JR/invoke @l_xmlPath :jm_getPath_0))))
(JR/signature 'AbXslHelper :jm_translate_2 "Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;" 'jm_translate_2_oLorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_)

    
(defn jm_translate_2_oLjava_lang_String_Ljava_lang_String_ [this p_xsltFilePath p_xmlFilePath]
  (let [ l_xsltFilePath (volatile! p_xsltFilePath) l_xmlFilePath (volatile! p_xmlFilePath) l_outputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (JR/jreturn (JR/to-string-of (JR/invoke (JR/scall 'XslHelper :jm_getInstance_0) :jm_translate_3 (JR/jvm-new javax.xml.transform.stream.StreamSource @l_xsltFilePath) (JR/jvm-new javax.xml.transform.stream.StreamSource @l_xmlFilePath) (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputStream)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'AbXslHelper :jm_translate_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_translate_2_oLjava_lang_String_Ljava_lang_String_)



