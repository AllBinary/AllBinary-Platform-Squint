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
;; package org.allbinary.logic.io.file.path

;;Used to correct user input for paths
(ns AbPathUtilOld (:require-macros [JR]))

(JR/register 'AbPathUtilOld nil '[])

(def jsv_instance (atom nil))
(def jsv_MIN (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))
(defn jstatic_MIN [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN)
(defn jstatic_set_MIN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AbPathUtilOld/jnew_0))
    (reset! jsv_MIN 4)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abPathData nil)
  (JR/fdefault this :filePathData nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abPathData (JR/scall 'AbPathData :jm_getInstance_0))
    (JR/fset this :filePathData (JR/scall 'FilePathData :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbPathUtilOld/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbPathUtilOld)] (jinit_0 o) o))

    
(defn jm_getExtension_1_oLorg_allbinary_logic_io_path_AbFilePath_ [this p_abFilePath]
  (let [ l_abFilePath p_abFilePath]
        (JR/invoke this :jm_getExtension_1 (JR/to-string-of l_abFilePath))))
(JR/signature 'AbPathUtilOld :jm_getExtension_1 "Lorg/allbinary/logic/io/path/AbFilePath;" 'jm_getExtension_1_oLorg_allbinary_logic_io_path_AbFilePath_)

(declare jm_getExtension_1_oLorg_allbinary_logic_io_path_AbFilePath_ jm_getExtension_1_oLorg_allbinary_logic_io_path_AbPath_ jm_getExtension_1_oLjava_lang_String_)
(defn jm_getExtension_1 [& jargs]
  (JR/overload "jm_getExtension_1" [["Lorg/allbinary/logic/io/path/AbFilePath;" jm_getExtension_1_oLorg_allbinary_logic_io_path_AbFilePath_]["Lorg/allbinary/logic/io/path/AbPath;" jm_getExtension_1_oLorg_allbinary_logic_io_path_AbPath_]["Ljava/lang/String;" jm_getExtension_1_oLjava_lang_String_]] (rest jargs) jargs))

    
(defn jm_getExtension_1_oLorg_allbinary_logic_io_path_AbPath_ [this p_abPath]
  (let [ l_abPath p_abPath]
        (JR/invoke this :jm_getExtension_1 (JR/to-string-of l_abPath))))
(JR/signature 'AbPathUtilOld :jm_getExtension_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_getExtension_1_oLorg_allbinary_logic_io_path_AbPath_)

    
(defn jm_getExtension_1_oLjava_lang_String_ [this p_filePath]
  (let [ l_filePath p_filePath l_beginIndex (volatile! nil) l_extension (volatile! nil)]
        (if (< (JR/slength l_filePath) (AbPathUtilOld/jstatic_MIN))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Could not be a file path since its less that 4 characters"))))
        (vreset! l_beginIndex (int (JR/unchecked-subtract (JR/slength l_filePath) (AbPathUtilOld/jstatic_MIN))))
        (vreset! l_extension (JR/invoke l_filePath :jm_substring_1 (int (JR/unchecked-add @l_beginIndex 1))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "FileExtension: ") (JR/s @l_extension)) this "getExtension()")))
        @l_extension))
(JR/signature 'AbPathUtilOld :jm_getExtension_1 "Ljava/lang/String;" 'jm_getExtension_1_oLjava_lang_String_)

    
(defn jm_getWithoutExtension_1_oLorg_allbinary_logic_io_path_AbFilePath_ [this p_abFilePath]
  (let [ l_abFilePath p_abFilePath]
        (JR/invoke this :jm_getWithoutExtension_1 (JR/to-string-of l_abFilePath))))
(JR/signature 'AbPathUtilOld :jm_getWithoutExtension_1 "Lorg/allbinary/logic/io/path/AbFilePath;" 'jm_getWithoutExtension_1_oLorg_allbinary_logic_io_path_AbFilePath_)

(declare jm_getWithoutExtension_1_oLorg_allbinary_logic_io_path_AbFilePath_ jm_getWithoutExtension_1_oLorg_allbinary_logic_io_path_AbPath_ jm_getWithoutExtension_1_oLjava_lang_String_)
(defn jm_getWithoutExtension_1 [& jargs]
  (JR/overload "jm_getWithoutExtension_1" [["Lorg/allbinary/logic/io/path/AbFilePath;" jm_getWithoutExtension_1_oLorg_allbinary_logic_io_path_AbFilePath_]["Lorg/allbinary/logic/io/path/AbPath;" jm_getWithoutExtension_1_oLorg_allbinary_logic_io_path_AbPath_]["Ljava/lang/String;" jm_getWithoutExtension_1_oLjava_lang_String_]] (rest jargs) jargs))

    
(defn jm_getWithoutExtension_1_oLorg_allbinary_logic_io_path_AbPath_ [this p_abPath]
  (let [ l_abPath p_abPath]
        (JR/invoke this :jm_getWithoutExtension_1 (JR/to-string-of l_abPath))))
(JR/signature 'AbPathUtilOld :jm_getWithoutExtension_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_getWithoutExtension_1_oLorg_allbinary_logic_io_path_AbPath_)

    
(defn jm_getWithoutExtension_1_oLjava_lang_String_ [this p_filePath]
  (let [ l_filePath p_filePath l_endIndex (volatile! nil) l_pathWithoutExtension (volatile! nil)]
        (if (< (JR/slength l_filePath) (AbPathUtilOld/jstatic_MIN))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Could not be a file path since its less that 4 characters"))))
        (vreset! l_endIndex (int (JR/unchecked-subtract (JR/slength l_filePath) (AbPathUtilOld/jstatic_MIN))))
        (vreset! l_pathWithoutExtension (JR/invoke l_filePath :jm_substring_2 0 @l_endIndex))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "FileWithoutExtension: ") (JR/s @l_pathWithoutExtension)) this "getWithoutExtension()")))
        @l_pathWithoutExtension))
(JR/signature 'AbPathUtilOld :jm_getWithoutExtension_1 "Ljava/lang/String;" 'jm_getWithoutExtension_1_oLjava_lang_String_)

    
(defn jm_isValid_1 [this p_path]
  (let [ l_path p_path](JR/method
        (if (AbPathUtilOld/jm_isValidStart_1 this l_path)
            (do
            (if (AbPathUtilOld/jm_isValidEnd_1 this l_path)
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'AbPathUtilOld :jm_isValid_1 "Ljava/lang/String;" 'jm_isValid_1)

    
(defn jm_isValidStart_1 [this p_path]
  (let [ l_path p_path]
        (if (== (JR/c2i (JR/char-at l_path 0)) (JR/c2i (JR/fget (JR/fget this :abPathData) :SEPARATORCHAR)))
            (do
            true)
            (do
            false))))
(JR/signature 'AbPathUtilOld :jm_isValidStart_1 "Ljava/lang/String;" 'jm_isValidStart_1)

    
(defn jm_isValidEnd_1 [this p_path]
  (let [ l_path p_path](JR/method
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 l_path)
            (do
            (JR/jreturn false)))
        (if (== (JR/c2i (JR/char-at l_path (int (JR/unchecked-subtract (JR/slength l_path) 1)))) (JR/c2i (JR/fget (JR/fget this :abPathData) :SEPARATORCHAR)))
            (do
            true)
            (do
            false)))))
(JR/signature 'AbPathUtilOld :jm_isValidEnd_1 "Ljava/lang/String;" 'jm_isValidEnd_1)

    
(defn jm_adjustStart_1 [this p_path]
  (let [ l_path (volatile! p_path)]
        (if (not (AbPathUtilOld/jm_isValidStart_1 this @l_path))
            (do
            (vreset! l_path (str (JR/s (JR/fget (JR/fget this :abPathData) :SEPARATOR)) (JR/s @l_path)))))
        @l_path))
(JR/signature 'AbPathUtilOld :jm_adjustStart_1 "Ljava/lang/String;" 'jm_adjustStart_1)

    
(defn jm_adjustEnd_1 [this p_path]
  (let [ l_path (volatile! p_path)]
        (if (not (AbPathUtilOld/jm_isValidEnd_1 this @l_path))
            (do
            (vreset! l_path (str (JR/s @l_path) (JR/s (JR/fget (JR/fget this :abPathData) :SEPARATOR))))))
        @l_path))
(JR/signature 'AbPathUtilOld :jm_adjustEnd_1 "Ljava/lang/String;" 'jm_adjustEnd_1)

    
(defn jm_adjust_1 [this p_path]
  (let [ l_path (volatile! p_path)](JR/method
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_path)
            (do
            (JR/jreturn (JR/fget (JR/fget this :abPathData) :SEPARATOR))))
        (if (>= (JR/invoke @l_path :jm_indexOf_1 "\\") 0)
            (do
            (vreset! l_path (JR/invoke @l_path :jm_replace_2 \\ (JR/fget (JR/fget this :abPathData) :SEPARATORCHAR)))))
        @l_path)))
(JR/signature 'AbPathUtilOld :jm_adjust_1 "Ljava/lang/String;" 'jm_adjust_1)

    
(defn jm_getNameFromPath_1 [this p_categoryPath]
  (let [ l_categoryPath p_categoryPath l_endIndex (volatile! nil) l_categoryName (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_endIndex (JR/invoke l_categoryPath :jm_lastIndexOf_1 (JR/fget (JR/fget this :abPathData) :SEPARATOR)))
            (if (< @l_endIndex 0)
                (do
                (vreset! l_endIndex (JR/invoke l_categoryPath :jm_lastIndexOf_1 (JR/fget (JR/fget this :filePathData) :SEPARATORCHAR)))))
            (if (< @l_endIndex 0)
                (do
                (JR/jreturn l_categoryPath)))
            (if (== (JR/slength l_categoryPath) (int (JR/unchecked-add @l_endIndex 1)))
                (do
                (vreset! l_categoryName (JR/invoke l_categoryPath :jm_substring_2 0 @l_endIndex))
                (JR/jreturn (JR/invoke this :jm_getNameFromPath_1 @l_categoryName)))
                (do
                (vreset! l_categoryName (JR/invoke l_categoryPath :jm_substring_1 (int (JR/unchecked-add @l_endIndex 1))))
                (JR/jreturn @l_categoryName)))))))
(JR/signature 'AbPathUtilOld :jm_getNameFromPath_1 "Ljava/lang/String;" 'jm_getNameFromPath_1)

    
(defn jm_removeNameFromPath_1 [this p_categoryPath]
  (let [ l_categoryPath p_categoryPath l_endIndex (volatile! nil) l_categoryName (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_endIndex (JR/invoke l_categoryPath :jm_lastIndexOf_1 (JR/fget (JR/fget this :abPathData) :SEPARATOR)))
            (if (< @l_endIndex 0)
                (do
                (vreset! l_endIndex (JR/invoke l_categoryPath :jm_lastIndexOf_1 (JR/fget (JR/fget this :filePathData) :SEPARATORCHAR)))))
            (if (< @l_endIndex 0)
                (do
                (JR/jreturn (JR/scall 'AbPath :jm_createAbPath_0))))
            (if (== (JR/slength l_categoryPath) (int (JR/unchecked-add @l_endIndex 1)))
                (do
                (JR/jreturn (JR/invoke this :jm_removeNameFromPath_1 (JR/invoke l_categoryPath :jm_substring_2 0 (int (JR/unchecked-subtract @l_endIndex 1))))))
                (do
                (vreset! l_categoryName (JR/invoke l_categoryPath :jm_substring_2 0 @l_endIndex))
                (JR/jreturn (AbPath/jnew_2 @l_categoryName (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))))))
(JR/signature 'AbPathUtilOld :jm_removeNameFromPath_1 "Ljava/lang/String;" 'jm_removeNameFromPath_1)



